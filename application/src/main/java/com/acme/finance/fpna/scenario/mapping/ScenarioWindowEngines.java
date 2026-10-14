package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioWindowEngines {
    private ScenarioWindowEngines() {}

    public static ScenarioWindowEngine defaultScenarioWindowEngine() {
        return new ScenarioWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumScenarioWindowAdjuster(46.6),
                        new TieredScenarioWindowAdjuster(
                                new ArrayList<>(List.of(1662.0, 3020.0, 6036.0, 7285.0)),
                                new ArrayList<>(List.of(0.9, 0.96, 0.89, 1.19))),
                        new PercentScenarioWindowAdjuster(6.5),
                        new TitleScenarioWindowAdjuster(new HashMap<>(Map.of("central", 0.85))),
                        new RoundingScenarioWindowAdjuster(0.25),
                        new CapScenarioWindowAdjuster(41548.0))),
                new ArrayList<>(),
                2.8,
                10320.8);
    }
}
