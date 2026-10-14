package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioScheduleEngines {
    private ScenarioScheduleEngines() {}

    public static ScenarioScheduleEngine defaultScenarioScheduleEngine(Registry flags) {
        return new ScenarioScheduleEngine(
                new ArrayList<>(List.of(
                        new FlaggedScenarioScheduleAdjuster(flags, "scenario-schedule-lenient", 0.2),
                        new TieredScenarioScheduleAdjuster(
                                new ArrayList<>(List.of(1112.0, 1676.0, 3630.0, 7738.0)),
                                new ArrayList<>(List.of(1.1, 0.99, 0.98, 1.08))),
                        new MinimumScenarioScheduleAdjuster(24.1),
                        new CategoryScenarioScheduleAdjuster(new HashMap<>(Map.of("south", 0.71, "retail", 1.28))))),
                new ArrayList<>(),
                4.7,
                5713.2);
    }
}
