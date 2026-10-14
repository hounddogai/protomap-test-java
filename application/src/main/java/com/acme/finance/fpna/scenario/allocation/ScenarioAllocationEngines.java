package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioAllocationEngines {
    private ScenarioAllocationEngines() {}

    public static ScenarioAllocationEngine defaultScenarioAllocationEngine() {
        return new ScenarioAllocationEngine(
                new ArrayList<>(List.of(
                        new PercentScenarioAllocationAdjuster(-16.6),
                        new NameScenarioAllocationAdjuster(
                                new HashMap<>(Map.of("online", 1.03, "north", 1.13, "central", 1.04))),
                        new RoundingScenarioAllocationAdjuster(0.1),
                        new ScenarioAllocationBookingDateOffsetAdjuster(0.08))),
                new ArrayList<>(),
                1.7,
                18085.2);
    }
}
