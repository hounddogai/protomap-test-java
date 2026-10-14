package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultScenarioWindowEngines {
    private DefaultScenarioWindowEngines() {}

    public static DefaultScenarioWindowEngine defaultDefaultScenarioWindowEngine() {
        return new DefaultScenarioWindowEngine(
                new ArrayList<>(List.of(
                        new SourceDefaultScenarioWindowAdjuster(
                                new HashMap<>(Map.of("north", 0.99, "south", 1.31, "retail", 1.32))),
                        new PercentDefaultScenarioWindowAdjuster(-22.9),
                        new CapDefaultScenarioWindowAdjuster(38155.0),
                        new TieredDefaultScenarioWindowAdjuster(
                                new ArrayList<>(List.of(2758.0, 3812.0, 4814.0, 9843.0)),
                                new ArrayList<>(List.of(1.05, 1.03, 1.19, 0.96))),
                        new MinimumDefaultScenarioWindowAdjuster(17.9))),
                new ArrayList<>(),
                1.3,
                29097.2);
    }
}
