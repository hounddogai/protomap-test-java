package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioMilestoneEngines {
    private ScenarioMilestoneEngines() {}

    public static ScenarioMilestoneEngine defaultScenarioMilestoneEngine() {
        return new ScenarioMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingScenarioMilestoneAdjuster(5.0),
                        new LabelScenarioMilestoneAdjuster(new HashMap<>(Map.of("retail", 1.08))),
                        new CapScenarioMilestoneAdjuster(23338.0),
                        new TieredScenarioMilestoneAdjuster(
                                new ArrayList<>(List.of(1374.0, 3484.0, 5072.0, 5575.0)),
                                new ArrayList<>(List.of(1.19, 1.14, 1.07, 0.94))),
                        new ScenarioMilestoneTaxRateOffsetAdjuster(1.98),
                        new PercentScenarioMilestoneAdjuster(19.0))),
                new ArrayList<>(),
                0.4,
                42694.8);
    }
}
