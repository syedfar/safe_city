package com.hydro.safecity.roadsafety.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.nativeCanvas
import com.hydro.safecity.roadsafety.model.RoadSafetyUiState

@Composable
fun BikeSimulatorCanvas(
    uiState: RoadSafetyUiState,
    onTickFrame: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(uiState.isPlaying) {
        if (uiState.isPlaying) {
            var lastNanos = withFrameNanos { it }
            while (uiState.isPlaying) {
                val now = withFrameNanos { it }
                val dt = (now - lastNanos) / 1_000_000_000f
                lastNanos = now
                onTickFrame(dt)
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "city_sim")
    val blinkerFlash by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(280, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "blinker"
    )

    // ADJUST VEHICLE SPEED HERE: higher durationMillis = slower vehicles, lower = faster
    val trafficScroll by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "traffic_pace"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // 1. Lush City Park Ground
        drawRect(color = Color(0xFF4D7C5B), size = size)

        // 2. Road Network Layout (Horizontal East-West Boulevard + Vertical North-South Avenue)
        val hRoadTop = h * 0.34f
        val hRoadHeight = h * 0.17f
        val hRoadBottom = hRoadTop + hRoadHeight

        val vRoadLeft = w * 0.44f
        val vRoadWidth = w * 0.14f
        val vRoadRight = vRoadLeft + vRoadWidth

        // Horizontal Road & Sidewalk
        drawRect(
            color = Color(0xFF94A3B8),
            topLeft = Offset(0f, hRoadTop - 10f),
            size = Size(w, hRoadHeight + 20f)
        )
        drawRect(
            color = Color(0xFF1E293B),
            topLeft = Offset(0f, hRoadTop),
            size = Size(w, hRoadHeight)
        )

        // Vertical Road & Sidewalk
        drawRect(
            color = Color(0xFF94A3B8),
            topLeft = Offset(vRoadLeft - 10f, 0f),
            size = Size(vRoadWidth + 20f, h)
        )
        drawRect(
            color = Color(0xFF1E293B),
            topLeft = Offset(vRoadLeft, 0f),
            size = Size(vRoadWidth, h)
        )

        // Double Yellow Dividers
        val hMidY = hRoadTop + hRoadHeight * 0.5f
        val vMidX = vRoadLeft + vRoadWidth * 0.5f
        drawLine(Color(0xFFFACC15), Offset(0f, hMidY - 2.5f), Offset(vRoadLeft, hMidY - 2.5f), strokeWidth = 2.5f)
        drawLine(Color(0xFFFACC15), Offset(0f, hMidY + 2.5f), Offset(vRoadLeft, hMidY + 2.5f), strokeWidth = 2.5f)
        drawLine(Color(0xFFFACC15), Offset(vRoadRight, hMidY - 2.5f), Offset(w, hMidY - 2.5f), strokeWidth = 2.5f)
        drawLine(Color(0xFFFACC15), Offset(vRoadRight, hMidY + 2.5f), Offset(w, hMidY + 2.5f), strokeWidth = 2.5f)

        drawLine(Color(0xFFFACC15), Offset(vMidX - 2.5f, hRoadBottom), Offset(vMidX - 2.5f, h), strokeWidth = 2.5f)
        drawLine(Color(0xFFFACC15), Offset(vMidX + 2.5f, hRoadBottom), Offset(vMidX + 2.5f, h), strokeWidth = 2.5f)

        // Dashed Lane Lines
        val dash = PathEffect.dashPathEffect(floatArrayOf(18f, 16f), 0f)
        drawLine(Color.White.copy(alpha = 0.55f), Offset(0f, hRoadTop + hRoadHeight * 0.25f), Offset(w, hRoadTop + hRoadHeight * 0.25f), strokeWidth = 2f, pathEffect = dash)
        drawLine(Color.White.copy(alpha = 0.55f), Offset(0f, hRoadTop + hRoadHeight * 0.75f), Offset(w, hRoadTop + hRoadHeight * 0.75f), strokeWidth = 2f, pathEffect = dash)
        drawLine(Color.White.copy(alpha = 0.55f), Offset(vRoadLeft + vRoadWidth * 0.25f, 0f), Offset(vRoadLeft + vRoadWidth * 0.25f, h), strokeWidth = 2f, pathEffect = dash)
        drawLine(Color.White.copy(alpha = 0.55f), Offset(vRoadLeft + vRoadWidth * 0.75f, 0f), Offset(vRoadLeft + vRoadWidth * 0.75f, h), strokeWidth = 2f, pathEffect = dash)

        // 3. Central Junction Box (Yellow Grid + Zebra Crosswalks)
        val jBoxLeft = vRoadLeft
        val jBoxTop = hRoadTop
        val jBoxW = vRoadWidth
        val jBoxH = hRoadHeight
        drawRect(
            color = Color(0xFFFACC15).copy(alpha = 0.14f),
            topLeft = Offset(jBoxLeft, jBoxTop),
            size = Size(jBoxW, jBoxH)
        )
        drawRect(
            color = Color(0xFFFACC15),
            topLeft = Offset(jBoxLeft, jBoxTop),
            size = Size(jBoxW, jBoxH),
            style = Stroke(width = 2.5f)
        )
        var step = 18f
        while (step < jBoxW) {
            drawLine(
                color = Color(0xFFFACC15).copy(alpha = 0.45f),
                start = Offset(jBoxLeft + step, jBoxTop),
                end = Offset(jBoxLeft, jBoxTop + step),
                strokeWidth = 1.5f
            )
            step += 18f
        }

        drawHorizontalZebra(jBoxLeft, jBoxTop - 22f, jBoxW, 16f)
        drawHorizontalZebra(jBoxLeft, hRoadBottom + 6f, jBoxW, 16f)
        drawVerticalZebra(jBoxLeft - 22f, jBoxTop, 16f, jBoxH)
        drawVerticalZebra(vRoadRight + 6f, jBoxTop, 16f, jBoxH)

        // 4. Destination Bay (Right Side Target Zone)
        val destX = w * uiState.destMapX
        val destY = h * uiState.destMapY
        drawRoundRect(
            color = Color(0xFF10B981).copy(alpha = 0.22f),
            topLeft = Offset(destX - 58f, destY - 24f),
            size = Size(116f, 48f),
            cornerRadius = CornerRadius(8f, 8f)
        )
        drawRoundRect(
            color = Color(0xFF34D399),
            topLeft = Offset(destX - 58f, destY - 24f),
            size = Size(116f, 48f),
            cornerRadius = CornerRadius(8f, 8f),
            style = Stroke(width = 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f))
        )
        drawCenteredText("DESTINATION BAY", destX, destY - 2f, Color.White, 10f)
        drawCenteredText("Safe City Hub", destX, destY + 12f, Color(0xFFA7F3D0), 8.5f)

        // 5. Detailed Bengaluru Architectural Buildings & Trees
        drawArchitecturalBuildings(w, h, hRoadTop, hRoadBottom)

        // 6. Controlled-Speed City Traffic (East-West & North-South)
        val car1X = ((0.08f + trafficScroll * 0.85f) % 1.05f) * w
        drawTopCar(car1X, hRoadTop + hRoadHeight * 0.22f, Color(0xFFFACC15), horizontal = true)

        val car2X = ((0.92f - trafficScroll * 0.75f + 1f) % 1.05f) * w
        drawTopCar(car2X, hRoadTop + hRoadHeight * 0.78f, Color(0xFF38BDF8), horizontal = true)

        val car3Y = ((0.12f + trafficScroll * 0.65f) % 1.05f) * h
        drawTopCar(vRoadLeft + vRoadWidth * 0.22f, car3Y, Color(0xFF10B981), horizontal = false)

        // High-visibility Emergency Ambulance in Level 5
        if (uiState.activeLevel?.levelNumber == 5) {
            val ambX = ((0.10f + trafficScroll * 1.15f) % 1.05f) * w
            drawTopCar(
                x = ambX,
                y = hRoadTop + hRoadHeight * 0.72f,
                color = Color.White,
                horizontal = true,
                isAmbulance = true,
                sirenFlash = blinkerFlash
            )
        }

        // 7. Player Motorbike on 2D City Map
        val bx = w * uiState.bikeMapX
        val by = h * uiState.bikeMapY
        drawMapMotorbike(
            x = bx,
            y = by,
            headingDeg = uiState.bikeHeadingDeg,
            helmetOn = uiState.helmetOn,
            leftBlinker = uiState.leftIndicatorOn && blinkerFlash > 0.5f,
            rightBlinker = uiState.rightIndicatorOn && blinkerFlash > 0.5f
        )
    }
}

private fun DrawScope.drawArchitecturalBuildings(
    w: Float,
    h: Float,
    hRoadTop: Float,
    hRoadBottom: Float
) {
    drawBuildingBlock(
        x = w * 0.25f,
        y = hRoadTop * 0.45f,
        bw = w * 0.14f,
        bh = hRoadTop * 0.58f,
        wallColor = Color(0xFF334155),
        accentColor = Color(0xFF64748B),
        title = "UB CITY & TECH TOWER",
        subtitle = "Corporate Stone & Glass Atrium"
    )

    drawBuildingBlock(
        x = w * 0.68f,
        y = hRoadTop * 0.45f,
        bw = w * 0.16f,
        bh = hRoadTop * 0.58f,
        wallColor = Color(0xFF4C1D95),
        accentColor = Color(0xFF7E22CE),
        title = "NAMMA METRO STATION",
        subtitle = "Purple Line Concourse & Skywalk"
    )

    drawBuildingBlock(
        x = w * 0.26f,
        y = h * 0.72f,
        bw = w * 0.14f,
        bh = h * 0.34f,
        wallColor = Color(0xFF1E293B),
        accentColor = Color(0xFFEF4444),
        title = "MANIPAL HOSPITAL",
        subtitle = "24x7 Trauma Center • Silence Zone"
    )

    drawBuildingBlock(
        x = w * 0.67f,
        y = h * 0.65f,
        bw = w * 0.12f,
        bh = h * 0.19f,
        wallColor = Color(0xFF9A3412),
        accentColor = Color(0xFFEA580C),
        title = "GARUDA MALL",
        subtitle = "Shopping, Multiplex & Food Court"
    )

    drawBuildingBlock(
        x = w * 0.67f,
        y = h * 0.88f,
        bw = w * 0.12f,
        bh = h * 0.14f,
        wallColor = Color(0xFF78350F),
        accentColor = Color(0xFFD97706),
        title = "INDIAN COFFEE HOUSE",
        subtitle = "Heritage Filter Coffee & Tiffin"
    )

    drawBuildingBlock(
        x = w * 0.86f,
        y = h * 0.66f,
        bw = w * 0.14f,
        bh = h * 0.16f,
        wallColor = Color(0xFF064E3B),
        accentColor = Color(0xFF10B981),
        title = "METRO ARRIVAL TERMINAL",
        subtitle = "Park Inside Green Bay"
    )

    val treeSpots = listOf(
        Offset(w * 0.12f, hRoadTop - 22f),
        Offset(w * 0.39f, hRoadTop - 22f),
        Offset(w * 0.61f, hRoadTop - 22f),
        Offset(w * 0.88f, hRoadTop - 22f),
        Offset(w * 0.12f, hRoadBottom + 24f),
        Offset(w * 0.39f, hRoadBottom + 24f),
        Offset(w * 0.61f, hRoadBottom + 24f),
        Offset(w * 0.88f, hRoadBottom + 24f)
    )
    treeSpots.forEach { pt ->
        drawCircle(Color(0xFF15803D), radius = 11f, center = pt)
        drawCircle(Color(0xFF22C55E), radius = 7.5f, center = Offset(pt.x - 2f, pt.y - 2f))
    }
}

private fun DrawScope.drawBuildingBlock(
    x: Float,
    y: Float,
    bw: Float,
    bh: Float,
    wallColor: Color,
    accentColor: Color,
    title: String,
    subtitle: String
) {
    val left = x - bw / 2f
    val top = y - bh / 2f
    drawRoundRect(
        color = wallColor,
        topLeft = Offset(left, top),
        size = Size(bw, bh),
        cornerRadius = CornerRadius(10f, 10f)
    )
    drawRoundRect(
        color = accentColor.copy(alpha = 0.45f),
        topLeft = Offset(left + 4f, top + 4f),
        size = Size(bw - 8f, bh - 8f),
        cornerRadius = CornerRadius(8f, 8f),
        style = Stroke(width = 2f)
    )
    drawCenteredText(title, x, y - 3f, Color.White, 9.5f)
    drawCenteredText(subtitle, x, y + 10f, Color.White.copy(alpha = 0.8f), 7.5f)
}

private fun DrawScope.drawHorizontalZebra(x: Float, y: Float, width: Float, height: Float) {
    val stripes = 6
    val sw = width / (stripes * 2f)
    for (i in 0 until stripes) {
        drawRect(
            color = Color.White.copy(alpha = 0.88f),
            topLeft = Offset(x + 4f + i * sw * 2f, y),
            size = Size(sw, height)
        )
    }
}

private fun DrawScope.drawVerticalZebra(x: Float, y: Float, width: Float, height: Float) {
    val stripes = 5
    val sh = height / (stripes * 2f)
    for (i in 0 until stripes) {
        drawRect(
            color = Color.White.copy(alpha = 0.88f),
            topLeft = Offset(x, y + 4f + i * sh * 2f),
            size = Size(width, sh)
        )
    }
}

private fun DrawScope.drawTopCar(
    x: Float,
    y: Float,
    color: Color,
    horizontal: Boolean,
    isAmbulance: Boolean = false,
    sirenFlash: Float = 0f
) {
    val w = if (isAmbulance) 38f else if (horizontal) 30f else 18f
    val h = if (isAmbulance) 22f else if (horizontal) 18f else 30f

    drawRoundRect(
        color = color,
        topLeft = Offset(x - w / 2f, y - h / 2f),
        size = Size(w, h),
        cornerRadius = CornerRadius(5f, 5f)
    )
    drawRoundRect(
        color = if (isAmbulance) Color(0xFFDC2626) else Color(0xFF0F172A).copy(alpha = 0.45f),
        topLeft = Offset(x - w / 2f, y - h / 2f),
        size = Size(w, h),
        cornerRadius = CornerRadius(5f, 5f),
        style = Stroke(width = if (isAmbulance) 2f else 1f)
    )

    if (isAmbulance) {
        // Red medical cross + flashing red/blue emergency beacon
        drawRect(Color(0xFFEF4444), Offset(x - 6f, y - 1.5f), Size(12f, 3f))
        drawRect(Color(0xFFEF4444), Offset(x - 1.5f, y - 6f), Size(3f, 12f))
        drawCircle(
            color = if (sirenFlash > 0.5f) Color(0xFFEF4444) else Color(0xFF2563EB),
            radius = 8.5f,
            center = Offset(x + w * 0.25f, y - h * 0.55f)
        )
        drawCenteredText("AMB", x, y - h * 0.65f, Color.White, 8.5f)
    }
}

private fun DrawScope.drawMapMotorbike(
    x: Float,
    y: Float,
    headingDeg: Float,
    helmetOn: Boolean,
    leftBlinker: Boolean,
    rightBlinker: Boolean
) {
    rotate(degrees = headingDeg + 90f, pivot = Offset(x, y)) {
        drawCircle(
            color = Color(0xFFFEF08A).copy(alpha = 0.25f),
            radius = 22f,
            center = Offset(x, y - 16f)
        )
        drawRoundRect(
            color = Color(0xFFEF4444),
            topLeft = Offset(x - 6f, y - 13f),
            size = Size(12f, 26f),
            cornerRadius = CornerRadius(5f, 5f)
        )
        drawCircle(
            color = if (helmetOn) Color(0xFFFACC15) else Color(0xFFFDBA74),
            radius = 5.5f,
            center = Offset(x, y + 1f)
        )
        if (leftBlinker) {
            drawCircle(Color(0xFFF59E0B), radius = 4f, center = Offset(x - 10f, y - 4f))
        }
        if (rightBlinker) {
            drawCircle(Color(0xFFF59E0B), radius = 4f, center = Offset(x + 10f, y - 4f))
        }
    }
}

private fun DrawScope.drawCenteredText(
    text: String,
    centerX: Float,
    baselineY: Float,
    color: Color,
    textSizeSp: Float
) {
    val paint = android.graphics.Paint().apply {
        this.color = android.graphics.Color.argb(
            (color.alpha * 255).toInt(),
            (color.red * 255).toInt(),
            (color.green * 255).toInt(),
            (color.blue * 255).toInt()
        )
        textAlign = android.graphics.Paint.Align.CENTER
        textSize = textSizeSp * density
        isFakeBoldText = true
        isAntiAlias = true
    }
    drawContext.canvas.nativeCanvas.drawText(text, centerX, baselineY, paint)
}