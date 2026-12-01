package com.hydro.safecity.roadsafety.data

import com.hydro.safecity.roadsafety.model.LevelDifficulty
import com.hydro.safecity.roadsafety.model.RoadSafetyLevel

object RoadSafetyLevelRepository {

    fun getAllLevels(): List<RoadSafetyLevel> = listOf(
        RoadSafetyLevel(
            levelNumber = 1,
            title = "Traffic Signal Challenge",
            difficulty = LevelDifficulty.EASY,
            rules = listOf(
                "Understand red, yellow and green signals.",
                "Stop completely behind the line at red.",
                "Slow down below 25 km/h at yellow.",
                "Turn with indicators on green toward Destination Bay."
            ),
            objectiveText = "Cross 5 signals & reach Destination Bay safely.",
            targetCount = 5,
            defaultSpeedLimit = 60,
            trackDistanceMeters = 300,
            requiresRightTurn = true
        ),
        RoadSafetyLevel(
            levelNumber = 2,
            title = "Save the Pedestrians",
            difficulty = LevelDifficulty.EASY,
            rules = listOf(
                "Identify zebra crossings around the junction.",
                "Stop before the white stripes for pedestrians.",
                "Give priority way to elderly citizens.",
                "Avoid hitting any pedestrian."
            ),
            objectiveText = "Help 5 pedestrians cross safely.",
            targetCount = 5,
            defaultSpeedLimit = 40,
            trackDistanceMeters = 320,
            requiresRightTurn = true
        ),
        RoadSafetyLevel(
            levelNumber = 3,
            title = "Speed Limit & E-Challan Control",
            difficulty = LevelDifficulty.MEDIUM,
            rules = listOf(
                "Watch changing 30 km/h, 40 km/h & 60 km/h speed signs.",
                "Reach Destination Bay strictly within posted limits.",
                "Overspeeding triggers automatic Indian MV Act e-challans (₹1,000).",
                "Keep your earned wallet balance intact."
            ),
            objectiveText = "Reach Destination Bay with ₹0 overspeeding fines.",
            targetCount = 1,
            defaultSpeedLimit = 60,
            trackDistanceMeters = 300,
            requiresRightTurn = true
        ),
        RoadSafetyLevel(
            levelNumber = 4,
            title = "Master of Road Signs",
            difficulty = LevelDifficulty.MEDIUM,
            rules = listOf(
                "Identify No Entry lane barriers and switch lanes.",
                "Follow one-way road & turn-indicator rules.",
                "Recognize dynamic speed-limit signs.",
                "Obey No U-Turn & Hospital Silence Zone restrictions."
            ),
            objectiveText = "Navigate through 10 road signs correctly.",
            targetCount = 10,
            defaultSpeedLimit = 60,
            trackDistanceMeters = 360,
            requiresRightTurn = true
        ),
        RoadSafetyLevel(
            levelNumber = 5,
            title = "Ultimate Road Safety Champion",
            difficulty = LevelDifficulty.HARD,
            rules = listOf(
                "Navigate dense Bengaluru rush-hour traffic.",
                "Pull aside to give way to emergency ambulances.",
                "Avoid overspeeding and obey all traffic signals.",
                "Dodge unexpected roadwork barricades & reach Destination Bay."
            ),
            objectiveText = "Complete the city challenge with zero traffic violations.",
            targetCount = 1,
            defaultSpeedLimit = 60,
            trackDistanceMeters = 360,
            requiresRightTurn = true
        )
    )
}