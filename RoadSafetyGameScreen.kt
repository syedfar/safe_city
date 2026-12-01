package com.hydro.safecity.roadsafety.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hydro.safecity.roadsafety.model.RoadSafetyUiState
import com.hydro.safecity.roadsafety.model.SignalLight
import com.hydro.safecity.roadsafety.viewmodel.RoadSafetyViewModel

@Composable
fun RoadSafetyModuleRoot(
    onExitModule: () -> Unit,
    roadSafetyViewModel: RoadSafetyViewModel = viewModel()
) {
    val uiState by roadSafetyViewModel.uiState.collectAsState()
    val activeLevel = uiState.activeLevel

    if (activeLevel == null) {
        RoadSafetyLevelSelectScreen(
            levels = uiState.levels,
            completedLevels = uiState.completedLevels,
            onBackToMissions = onExitModule,
            onSelectLevel = { roadSafetyViewModel.startLevel(it) }
        )
    } else {
        BikeSimulationGameplayScreen(
            uiState = uiState,
            viewModel = roadSafetyViewModel
        )
    }
}

@Composable
private fun BikeSimulationGameplayScreen(
    uiState: RoadSafetyUiState,
    viewModel: RoadSafetyViewModel
) {
    val level = uiState.activeLevel ?: return

    Box(modifier = Modifier.fillMaxSize()) {
        BikeSimulatorCanvas(
            uiState = uiState,
            onTickFrame = { dt -> viewModel.updateFrame(dt) },
            modifier = Modifier.fillMaxSize()
        )

        // Top Telemetry Bar matching Reference Screenshot
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left Cluster: Back + Earned Wallet + Level/Bike + Violations
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF0F172A).copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        IconButton(
                            onClick = { viewModel.exitToLevelSelect() },
                            modifier = Modifier.size(26.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Levels", tint = Color.White, modifier = Modifier.size(16.dp))
                        }
                        Column {
                            Text("EARNED WALLET", color = Color(0xFF94A3B8), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                            Text("₹${uiState.walletBalance}", color = Color(0xFFFACC15), fontSize = 12.sp, fontWeight = FontWeight.Black)
                        }
                        Column {
                            Text("LEVEL ${level.levelNumber}", color = Color(0xFF94A3B8), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                            Text("Activa 6G", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        Column {
                            Text("VIOLATIONS", color = Color(0xFF94A3B8), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                            Text("${uiState.violationCount}", color = if (uiState.violationCount > 0) Color(0xFFEF4444) else Color.White, fontSize = 12.sp, fontWeight = FontWeight.Black)
                        }
                    }
                }

                // Center Cluster: Speedometer + Speed Limit Sign + Junction Signal Status
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF0F172A).copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${uiState.speedKmh.toInt()}",
                                color = if (uiState.speedKmh > uiState.activeSpeedLimit) Color(0xFFEF4444) else Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black
                            )
                            Text("KM/H", color = Color(0xFF94A3B8), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                        }

                        Surface(
                            modifier = Modifier.size(26.dp),
                            shape = CircleShape,
                            color = Color.White,
                            border = BorderStroke(2.5.dp, Color(0xFFDC2626))
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("${uiState.activeSpeedLimit}", color = Color(0xFF0F172A), fontSize = 10.sp, fontWeight = FontWeight.Black)
                            }
                        }

                        val sigColor = when (uiState.junctionSignalState) {
                            SignalLight.RED -> Color(0xFFEF4444)
                            SignalLight.YELLOW -> Color(0xFFFACC15)
                            SignalLight.GREEN -> Color(0xFF22C55E)
                        }
                        Column {
                            Text("JUNCTION SIGNAL", color = Color(0xFF94A3B8), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                            Text(
                                text = "${uiState.junctionSignalState.name} (${uiState.junctionSignalSeconds}s)",
                                color = sigColor,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }

                // Right Cluster: Distance Remaining & Helmet Status
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF0F172A).copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${uiState.remainingMeters}m to Bay",
                            color = Color(0xFF34D399),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = CircleShape,
                            color = if (uiState.helmetOn) Color(0xFF065F46) else Color(0xFF7F1D1D)
                        ) {
                            Text(
                                text = if (uiState.helmetOn) "HELMET ON" else "HELMET OFF",
                                color = if (uiState.helmetOn) Color(0xFF34D399) else Color(0xFFFCA5A5),
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            // Guidance Strip
            Surface(
                shape = CircleShape,
                color = Color(0xFF0F172A).copy(alpha = 0.85f)
            ) {
                Text(
                    text = uiState.activeBannerHint,
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp)
                )
            }

            uiState.latestViolation?.let { fine ->
                Surface(
                    onClick = { viewModel.dismissViolationToast() },
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFDC2626),
                    border = BorderStroke(1.5.dp, Color.White)
                ) {
                    Text(
                        text = "E-CHALLAN: ${fine.title} (-₹${fine.fineAmount} • ${fine.section})",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        // Bottom Controls (Left Turn/Steer/Indicators/Helmet/Horn + Right Brake/Gas)
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    SmallToggleChip("◀ IND", uiState.leftIndicatorOn, Color(0xFFF59E0B)) { viewModel.toggleLeftIndicator() }
                    SmallToggleChip("IND ▶", uiState.rightIndicatorOn, Color(0xFFF59E0B)) { viewModel.toggleRightIndicator() }
                    SmallToggleChip(if (uiState.helmetOn) "HELMET ✓" else "HELMET!", uiState.helmetOn, Color(0xFF10B981)) { viewModel.toggleHelmet() }
                    SmallToggleChip("HORN", false, Color(0xFF38BDF8)) { viewModel.triggerHorn() }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    HoldControlButton(
                        label = "◀ TURN LEFT",
                        containerColor = Color(0xFF1E293B),
                        onHoldChanged = { held -> viewModel.steerDirection = if (held) -1 else 0 },
                        modifier = Modifier.size(width = 94.dp, height = 46.dp)
                    )
                    HoldControlButton(
                        label = "TURN RIGHT ▶",
                        containerColor = Color(0xFF1E293B),
                        onHoldChanged = { held -> viewModel.steerDirection = if (held) 1 else 0 },
                        modifier = Modifier.size(width = 104.dp, height = 46.dp)
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                HoldControlButton(
                    label = "BRAKE",
                    containerColor = Color(0xFFDC2626),
                    onHoldChanged = { held -> viewModel.isBraking = held },
                    modifier = Modifier.size(width = 86.dp, height = 54.dp)
                )
                HoldControlButton(
                    label = "GAS",
                    containerColor = Color(0xFF059669),
                    onHoldChanged = { held -> viewModel.isAccelerating = held },
                    modifier = Modifier.size(width = 92.dp, height = 62.dp)
                )
            }
        }

        if (uiState.isLevelComplete || uiState.isLevelFailed) {
            LevelResultDialog(
                isSuccess = uiState.isLevelComplete,
                levelTitle = "Level ${level.levelNumber}: ${level.title}",
                walletRemaining = uiState.walletBalance,
                violations = uiState.violationCount,
                failReason = uiState.failReason,
                onRetry = { viewModel.startLevel(level) },
                onBackToLevels = { viewModel.exitToLevelSelect() }
            )
        }
    }
}

@Composable
private fun SmallToggleChip(
    label: String,
    active: Boolean,
    activeColor: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(9.dp),
        color = if (active) activeColor else Color(0xFF0F172A).copy(alpha = 0.88f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f))
    ) {
        Text(
            text = label,
            color = if (active) Color(0xFF0F172A) else Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
        )
    }
}

@Composable
private fun HoldControlButton(
    label: String,
    containerColor: Color,
    onHoldChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.pointerInput(label) {
            detectTapGestures(
                onPress = {
                    onHoldChanged(true)
                    tryAwaitRelease()
                    onHoldChanged(false)
                }
            )
        },
        shape = RoundedCornerShape(14.dp),
        color = containerColor.copy(alpha = 0.92f),
        border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.65f)),
        shadowElevation = 5.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun LevelResultDialog(
    isSuccess: Boolean,
    levelTitle: String,
    walletRemaining: Int,
    violations: Int,
    failReason: String,
    onRetry: () -> Unit,
    onBackToLevels: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.65f)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.widthIn(max = 440.dp),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
            border = BorderStroke(2.dp, if (isSuccess) Color(0xFF34D399) else Color(0xFFEF4444))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = if (isSuccess) Icons.Rounded.EmojiEvents else Icons.Rounded.Gavel,
                    contentDescription = null,
                    tint = if (isSuccess) Color(0xFFFACC15) else Color(0xFFEF4444),
                    modifier = Modifier.size(44.dp)
                )
                Text(
                    text = if (isSuccess) "LEVEL CLEARED!" else "TRAFFIC VIOLATION ALERT",
                    color = if (isSuccess) Color(0xFF34D399) else Color(0xFFFCA5A5),
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp
                )
                Text(
                    text = levelTitle,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Text(
                    text = if (isSuccess) {
                        "Earned Wallet: ₹$walletRemaining • Traffic Violations: $violations"
                    } else {
                        failReason
                    },
                    color = Color(0xFFCBD5E1),
                    textAlign = TextAlign.Center,
                    fontSize = 13.sp
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onRetry,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Retry Level", color = Color.White)
                    }
                    Button(
                        onClick = onBackToLevels,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFACC15),
                            contentColor = Color(0xFF0F172A)
                        )
                    ) {
                        Text("All 5 Levels", fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    }
}