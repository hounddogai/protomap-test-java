package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyScenarioScheduleEngines {
    private LegacyScenarioScheduleEngines() {}

    public static LegacyScenarioScheduleEngine defaultLegacyScenarioScheduleEngine() {
        return new LegacyScenarioScheduleEngine(
                new ArrayList<>(List.of(
                        new RoundingLegacyScenarioScheduleAdjuster(0.5),
                        new CategoryLegacyScenarioScheduleAdjuster(new HashMap<>(Map.of("retail", 1.08))),
                        new MinimumLegacyScenarioScheduleAdjuster(45.7))),
                new ArrayList<>(),
                3.8,
                54048.7);
    }
}
