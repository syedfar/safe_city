package com.hydro.safecity.roadsafety.model

enum class LevelDifficulty(val label: String) {
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard")
}

enum class SignalLight {
    GREEN, YELLOW, RED
}

enum class RoadSignType(val title: String, val code: String, val instruction: String) {
    SPEED_30("Speed Limit 30", "30", "Keep speed at or below 30 km/h"),
    SPEED_40("Speed Limit 40", "40", "Keep speed at or below 40 km/h"),
    SPEED_60("Speed Limit 60", "60", "Keep speed at or below 60 km/h"),
    NO_ENTRY("No Entry Ahead", "NO ENTRY", "Switch to the open right lane"),
    ONE_WAY("One-Way Corridor", "ONE WAY", "Stay in forward flow lane only"),
    NO_UTURN("No U-Turn Zone", "NO U-TURN", "Continue straight; do not turn back"),
    SILENCE_ZONE("Hospital Silence Zone", "NO HORN", "Do not honk near hospital")
}

data class RoadSafetyLevel(
    val levelNumber: Int,
    val title: String,
    val difficulty: LevelDifficulty,
    val rules: List<String>,
    val objectiveText: String,
    val targetCount: Int,
    val startingWallet: Int = 5000,
    val defaultSpeedLimit: Int = 60,
    val trackDistanceMeters: Int = 320,
    val requiresRightTurn: Boolean = false
)

data class TrafficSignalEntity(
    val id: Int,
    val roadY: Float,
    val light: SignalLight,
    val timerSec: Float,
    val evaluated: Boolean = false
)

data class ZebraCrossingEntity(
    val id: Int,
    val roadY: Float,
    val pedestrianName: String,
    val isElderly: Boolean,
    val pedProgress: Float,
    val helped: Boolean = false
)

data class RoadSignEntity(
    val id: Int,
    val roadY: Float,
    val type: RoadSignType,
    val blockedLeftLane: Boolean = false,
    val evaluated: Boolean = false
)

data class TrafficVehicleEntity(
    val id: Int,
    val lane: Int,
    val roadY: Float,
    val speedKmh: Float,
    val isAmbulance: Boolean = false,
    val ambulanceYielded: Boolean = false,
    val colorHex: Long = 0xFF3B82F6
)

data class RoadHazardEntity(
    val id: Int,
    val lane: Int,
    val roadY: Float,
    val label: String,
    val cleared: Boolean = false
)

data class ViolationToast(
    val id: Long,
    val title: String,
    val fineAmount: Int,
    val section: String
)

data class RoadSafetyUiState(
    val levels: List<RoadSafetyLevel> = emptyList(),
    val completedLevels: Set<Int> = emptySet(),
    val activeLevel: RoadSafetyLevel? = null,
    val isPlaying: Boolean = false,
    val isLevelComplete: Boolean = false,
    val isLevelFailed: Boolean = false,
    val failReason: String = "",

    // Bike Map & Turn Telemetry (Normalized map coords 0f..1f)
    val bikeLaneX: Float = 0.25f,
    val bikeRoadY: Float = 0f,
    val bikeMapX: Float = 0.52f,
    val bikeMapY: Float = 0.78f,
    val bikeHeadingDeg: Float = -90f, // -90 = North (up), 0 = East (right), 180 = West (left)
    val destMapX: Float = 0.82f,
    val destMapY: Float = 0.43f,
    val junctionSignalState: SignalLight = SignalLight.RED,
    val junctionSignalSeconds: Int = 2,

    val speedKmh: Float = 0f,
    val activeSpeedLimit: Int = 60,
    val helmetOn: Boolean = false,
    val leftIndicatorOn: Boolean = false,
    val rightIndicatorOn: Boolean = false,
    val inSilenceZone: Boolean = false,

    // Economy & Objective Progress
    val walletBalance: Int = 5000,
    val objectiveProgress: Int = 0,
    val violationCount: Int = 0,
    val totalFinesPaid: Int = 0,
    val activeBannerHint: String = "Tap HELMET (ON), hold GAS toward the junction, and use indicators when turning!",
    val latestViolation: ViolationToast? = null,

    // Live World Entities
    val signals: List<TrafficSignalEntity> = emptyList(),
    val crossings: List<ZebraCrossingEntity> = emptyList(),
    val signs: List<RoadSignEntity> = emptyList(),
    val vehicles: List<TrafficVehicleEntity> = emptyList(),
    val hazards: List<RoadHazardEntity> = emptyList()
) {
    val remainingMeters: Int
        get() = ((activeLevel?.trackDistanceMeters ?: 320) - bikeRoadY.toInt()).coerceAtLeast(0)
}