package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveScenarioScheduleEngines {
    private AdaptiveScenarioScheduleEngines() {}

    public static AdaptiveScenarioScheduleEngine defaultAdaptiveScenarioScheduleEngine() {
        return new AdaptiveScenarioScheduleEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveScenarioScheduleAdjuster(0.05),
                        new CountryAdaptiveScenarioScheduleAdjuster(new HashMap<>(Map.of("north", 0.73))),
                        new TieredAdaptiveScenarioScheduleAdjuster(
                                new ArrayList<>(List.of(1894.0, 3896.0, 5579.0, 7172.0)),
                                new ArrayList<>(List.of(1.1, 1.09, 0.84, 0.87))))),
                new ArrayList<>(),
                2.3,
                72167.1);
    }
}
