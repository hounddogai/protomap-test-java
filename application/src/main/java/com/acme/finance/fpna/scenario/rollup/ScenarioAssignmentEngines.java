package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioAssignmentEngines {
    private ScenarioAssignmentEngines() {}

    public static ScenarioAssignmentEngine defaultScenarioAssignmentEngine(Registry flags) {
        return new ScenarioAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingScenarioAssignmentAdjuster(0.05),
                        new PercentScenarioAssignmentAdjuster(9.2),
                        new NameScenarioAssignmentAdjuster(new HashMap<>(Map.of("north", 1.03, "south", 0.76, "central", 0.75))),
                        new FlaggedScenarioAssignmentAdjuster(flags, "scenario-assignment-rolling", -8.9),
                        new ScenarioAssignmentCostOffsetAdjuster(1.72))),
                new ArrayList<>(),
                0.3,
                22531.3);
    }
}
