package com.hydro.safecity.data

import com.hydro.safecity.model.*

object MissionRepository {

    fun getAllMissions(): List<Mission> = listOf(
        // MISSION 1: TRAFFIC RULES
        Mission(
            id = MissionId.TRAFFIC_RULES,
            number = 1,
            title = "Mission 1: Traffic Rules",
            tagline = "Protect commuters, enforce zebra crossings, and prevent road collisions.",
            sdgFocus = "UN SDG 3.6 & 11.2 • Road Safety",
            badgeTitle = "Road Safety Sentinel",
            scenarios = listOf(
                Scenario(
                    id = "m1_s1",
                    title = "Crosswalk Signal Breach",
                    backdrop = SceneBackdrop.DAY_JUNCTION,
                    briefing = "Morning school rush! A helmetless rider is accelerating toward a red signal while students wait at the zebra crossing.",
                    timeLimitSeconds = 18,
                    hotspot = HazardHotspot(
                        id = "h_red_light",
                        title = "Speeding Rider & Blocked Crosswalk",
                        xFraction = 0.42f,
                        yFraction = 0.68f,
                        hintText = "Tap the speeding scooter near the crosswalk!"
                    ),
                    choices = listOf(
                        ActionChoice(
                            id = "m1_s1_c1",
                            title = "Trigger Smart Signal & Halt Crossing",
                            subtitle = "Hold pedestrians safely and flash early warning beacons to stop the rider.",
                            isResponsible = true,
                            safetyDelta = 15,
                            outcomeTitle = "Collision Averted!",
                            outcomeAnimation = OutcomeAnimation.TRAFFIC_FLOW_RESTORED,
                            consequenceSummary = "The warning beacon alerts the rider in time to brake before the white stop line. Students cross safely once all lanes halt.",
                            civicTakeaway = "Motor Vehicles Act: Always stop behind the stop line, wear BIS-certified helmets, and yield right-of-way at zebra crossings."
                        ),
                        ActionChoice(
                            id = "m1_s1_c2",
                            title = "Wave Students Across Immediately",
                            subtitle = "Assume the oncoming scooter will slow down on its own.",
                            isResponsible = false,
                            safetyDelta = -15,
                            outcomeTitle = "Near-Miss Panic!",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "Never assume a speeding vehicle will stop. Always establish eye contact and confirm full wheel halt before stepping onto the road.",
                            civicTakeaway = "Defensive pedestrian awareness prevents sudden braking and multi-vehicle pileups."
                        ),
                        ActionChoice(
                            id = "m1_s1_c3",
                            title = "Ignore & Let Traffic Self-Regulate",
                            subtitle = "Stay passive while vehicles encroach onto the pedestrian crossing.",
                            isResponsible = false,
                            safetyDelta = -10,
                            outcomeTitle = "Gridlock & Stranded Pedestrians",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "Vehicles block the entire crosswalk, forcing children to weave dangerously between bumpers.",
                            civicTakeaway = "Respecting lane discipline keeps intersections flowing for everyone."
                        )
                    )
                ),
                Scenario(
                    id = "m1_s2",
                    title = "Blind-Turn Cyclist Injury",
                    backdrop = SceneBackdrop.DAY_JUNCTION,
                    briefing = "A cyclist has fallen just past a blind curve with fast traffic approaching from behind.",
                    timeLimitSeconds = 20,
                    hotspot = HazardHotspot(
                        id = "h_fallen_cyclist",
                        title = "Injured Cyclist in Blind Spot",
                        xFraction = 0.64f,
                        yFraction = 0.72f,
                        hintText = "Tap the fallen cyclist to secure the perimeter!"
                    ),
                    choices = listOf(
                        ActionChoice(
                            id = "m1_s2_c1",
                            title = "Place Warning Cone & Dial Emergency",
                            subtitle = "Alert oncoming cars early and call 112 for medical dispatch.",
                            isResponsible = true,
                            requiredHelpline = "112",
                            helplineLabel = "National Emergency Response (112)",
                            safetyDelta = 15,
                            outcomeTitle = "Golden Hour Response Activated!",
                            outcomeAnimation = OutcomeAnimation.AMBULANCE_DISPATCHED,
                            consequenceSummary = "Oncoming drivers slow down 50 meters early, and the ambulance reaches the cyclist smoothly without secondary collisions.",
                            civicTakeaway = "Good Samaritan Law protects citizens who assist road accident victims and call 112/1073 from legal or police harassment."
                        ),
                        ActionChoice(
                            id = "m1_s2_c2",
                            title = "Form a Crowd Around the Victim",
                            subtitle = "Gather everyone tightly around the cyclist without warning oncoming traffic.",
                            isResponsible = false,
                            safetyDelta = -15,
                            outcomeTitle = "Blocked Emergency Access!",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "Crowding restricts fresh air, hides the hazard from approaching cars, and delays emergency responders.",
                            civicTakeaway = "Always secure oncoming traffic visibility first and keep an open corridor for paramedics."
                        )
                    )
                )
            )
        ),

        // MISSION 2: VOICE OF SAFETY
        Mission(
            id = MissionId.VOICE_OF_SAFETY,
            number = 2,
            title = "Mission 2: Voice of Safety",
            tagline = "Champion women's safety, safe bystander intervention, and public accountability.",
            sdgFocus = "UN SDG 5.2 & 11.7 • Safe Public Spaces",
            badgeTitle = "Voice of Safety Ally",
            scenarios = listOf(
                Scenario(
                    id = "m2_s1",
                    title = "Evening Bus Stop Harassment",
                    backdrop = SceneBackdrop.EVENING_BUS_STOP,
                    briefing = "8:45 PM at an underlit bus shelter. Two individuals are cornering and verbally harassing a lone commuter.",
                    timeLimitSeconds = 18,
                    hotspot = HazardHotspot(
                        id = "h_bus_harassment",
                        title = "Commuter Facing Verbal Harassment",
                        xFraction = 0.36f,
                        yFraction = 0.65f,
                        hintText = "Tap the bus shelter situation to intervene safely!"
                    ),
                    choices = listOf(
                        ActionChoice(
                            id = "m2_s1_c1",
                            title = "Use '5Ds' Distract + Call Women Helpline",
                            subtitle = "Step in calmly asking about the next bus route to break the harassment, then dial 1091.",
                            isResponsible = true,
                            requiredHelpline = "1091",
                            helplineLabel = "Women Helpline (1091)",
                            safetyDelta = 20,
                            outcomeTitle = "Safe De-escalation & Patrol Dispatch!",
                            outcomeAnimation = OutcomeAnimation.BYSTANDER_SHIELD_AND_PATROL,
                            consequenceSummary = "Your calm distraction breaks the harassers' focus without escalating violence. Other commuters step closer, and 1091 patrol arrives.",
                            civicTakeaway = "The 5Ds of Bystander Intervention (Distract, Delegate, Document, Delay, Direct) empower citizens to stop harassment safely."
                        ),
                        ActionChoice(
                            id = "m2_s1_c2",
                            title = "Start an Aggressive Physical Fight",
                            subtitle = "Charge at the harassers angrily without alerting anyone nearby.",
                            isResponsible = false,
                            safetyDelta = -15,
                            outcomeTitle = "Dangerous Escalation!",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "Unplanned physical confrontation puts both you and the commuter at risk of severe harm.",
                            civicTakeaway = "Prioritize the targeted person's safety and bring in public visibility and official responders."
                        ),
                        ActionChoice(
                            id = "m2_s1_c3",
                            title = "Look Away & Pretend Not to Notice",
                            subtitle = "Walk past silently so you don't get involved.",
                            isResponsible = false,
                            safetyDelta = -15,
                            outcomeTitle = "Silence Enables Harm",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "When bystanders stay silent, perpetrators feel invisible and unaccountable in public spaces.",
                            civicTakeaway = "Even a simple, non-confrontational check-in ('Are you okay? Let's wait near the shop') changes the outcome."
                        )
                    )
                ),
                Scenario(
                    id = "m2_s2",
                    title = "Unlit Market Street Stalking",
                    backdrop = SceneBackdrop.MARKET_ALLEY,
                    briefing = "A college student notices someone persistently trailing her near closing shops. She looks distressed.",
                    timeLimitSeconds = 18,
                    hotspot = HazardHotspot(
                        id = "h_stalking",
                        title = "Persistent Stalking Near Dim Alley",
                        xFraction = 0.58f,
                        yFraction = 0.66f,
                        hintText = "Tap the distressed student near the market lane!"
                    ),
                    choices = listOf(
                        ActionChoice(
                            id = "m2_s2_c1",
                            title = "Delegate to Open Pharmacy & Call 112",
                            subtitle = "Guide her into the bright pharmacy, alert the staff, and report the location to 112.",
                            isResponsible = true,
                            requiredHelpline = "112",
                            helplineLabel = "Emergency Police Dispatch (112)",
                            safetyDelta = 20,
                            outcomeTitle = "Safe Haven Secured!",
                            outcomeAnimation = OutcomeAnimation.SAFE_SHOP_ESCORT,
                            consequenceSummary = "Moving into a well-lit commercial space with witnesses immediately deters the stalker while police log the incident.",
                            civicTakeaway = "Section 78 of Bharatiya Nyaya Sanhita (BNS) penalizes stalking; connecting victims to well-lit safe zones is critical."
                        ),
                        ActionChoice(
                            id = "m2_s2_c2",
                            title = "Tell Her to Run Through the Dark Shortcut",
                            subtitle = "Advise her to hurry alone down an empty unlit lane.",
                            isResponsible = false,
                            safetyDelta = -15,
                            outcomeTitle = "Increased Vulnerability!",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "Isolated, unlit shortcuts remove public witnesses and make emergency response harder.",
                            civicTakeaway = "Always move toward populated, well-lit establishments and community anchors."
                        )
                    )
                )
            )
        ),

        // MISSION 3: SAVE THE FUTURE
        Mission(
            id = MissionId.SAVE_THE_FUTURE,
            number = 3,
            title = "Mission 3: Save the Future",
            tagline = "Eliminate child labour, uphold the Right to Education, and report exploitation.",
            sdgFocus = "UN SDG 4.1 & 8.7 • Child Protection",
            badgeTitle = "Guardian of Childhood",
            scenarios = listOf(
                Scenario(
                    id = "m3_s1",
                    title = "School-Hour Roadside Stall Labour",
                    backdrop = SceneBackdrop.SCHOOL_ROAD_STALL,
                    briefing = "10:30 AM on a weekday. Across from the government school gate, a 10-year-old boy is carrying heavy boiling tea kettles.",
                    timeLimitSeconds = 20,
                    hotspot = HazardHotspot(
                        id = "h_tea_stall_child",
                        title = "Underage Child Working During School Hours",
                        xFraction = 0.34f,
                        yFraction = 0.67f,
                        hintText = "Tap the roadside stall across from the school!"
                    ),
                    choices = listOf(
                        ActionChoice(
                            id = "m3_s1_c1",
                            title = "Note Location & Call CHILDLINE 1098",
                            subtitle = "Refuse to normalize child labour and report confidentially to 1098 for rescue & school enrollment.",
                            isResponsible = true,
                            requiredHelpline = "1098",
                            helplineLabel = "CHILDLINE India (1098)",
                            safetyDelta = 20,
                            outcomeTitle = "Child Rescued & Enrolled in School!",
                            outcomeAnimation = OutcomeAnimation.CHILDLINE_SCHOOL_TRANSITION,
                            consequenceSummary = "CHILDLINE outreach officers intervene legally, counsel the family on welfare schemes, and transition the child into classroom learning.",
                            civicTakeaway = "Under the Child Labour (Prohibition & Regulation) Act and RTE Act, employing children under 14 is strictly illegal—every child belongs in school."
                        ),
                        ActionChoice(
                            id = "m3_s1_c2",
                            title = "Give the Child a Tip & Order Tea",
                            subtitle = "Feel sympathetic but continue supporting a business employing underage children.",
                            isResponsible = false,
                            safetyDelta = -15,
                            outcomeTitle = "Exploitation Continues",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "Tipping while ignoring the violation keeps the child trapped out of school and exposed to burn injuries.",
                            civicTakeaway = "Ethical consumer choices and official reporting break the cycle of child labour."
                        ),
                        ActionChoice(
                            id = "m3_s1_c3",
                            title = "Scold the Child for Not Being in Class",
                            subtitle = "Blame the child instead of addressing the employer and system.",
                            isResponsible = false,
                            safetyDelta = -10,
                            outcomeTitle = "Misplaced Blame",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "Children in labour are victims of coercion or poverty—blaming them scares them away from trusted adults.",
                            civicTakeaway = "Engage trained child-protection responders via 1098 rather than intimidating the child."
                        )
                    )
                ),
                Scenario(
                    id = "m3_s2",
                    title = "Hazardous Workshop Exploitation",
                    backdrop = SceneBackdrop.WORKSHOP_PERIMETER,
                    briefing = "Behind a covered roadside shed, young adolescents are handling toxic adhesives and heavy metal scrap without protective gear.",
                    timeLimitSeconds = 20,
                    hotspot = HazardHotspot(
                        id = "h_hazardous_shed",
                        title = "Hazardous Adolescent Labour Detected",
                        xFraction = 0.65f,
                        yFraction = 0.64f,
                        hintText = "Tap the hazardous workshop perimeter!"
                    ),
                    choices = listOf(
                        ActionChoice(
                            id = "m3_s2_c1",
                            title = "Report Hazardous Employment via 1098",
                            subtitle = "Trigger an official Labour & Child Welfare inspection with exact landmark details.",
                            isResponsible = true,
                            requiredHelpline = "1098",
                            helplineLabel = "CHILDLINE Protection (1098)",
                            safetyDelta = 20,
                            outcomeTitle = "Hazardous Unit Sealed & Youth Protected!",
                            outcomeAnimation = OutcomeAnimation.CHILDLINE_SCHOOL_TRANSITION,
                            consequenceSummary = "Authorities halt the hazardous operation, provide medical screening, and connect the youth to safe vocational education.",
                            civicTakeaway = "Employing adolescents (14–18 years) in hazardous processes is a cognizable offense. Call 1098 or 112 immediately."
                        ),
                        ActionChoice(
                            id = "m3_s2_c2",
                            title = "Confront the Workshop Owner Alone",
                            subtitle = "Threaten the employer directly without official authorities present.",
                            isResponsible = false,
                            safetyDelta = -15,
                            outcomeTitle = "Employer Hides the Children!",
                            outcomeAnimation = OutcomeAnimation.ESCALATION_WARNING,
                            consequenceSummary = "Tipping off an exploitative employer lets them relocate the children before rescue teams arrive.",
                            civicTakeaway = "Confidential reporting to 1098 enables surprise inspections that actually rescue the children."
                        )
                    )
                )
            )
        )
    )
}