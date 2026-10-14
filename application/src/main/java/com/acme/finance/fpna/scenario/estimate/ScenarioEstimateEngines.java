package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioEstimateEngines {
    private ScenarioEstimateEngines() {}

    public static ScenarioEstimateEngine defaultScenarioEstimateEngine(Registry flags) {
        return new ScenarioEstimateEngine(
                new ArrayList<>(List.of(
                        new ScenarioEstimateRetriesOffsetAdjuster(1.43),
                        new FlaggedScenarioEstimateAdjuster(flags, "scenario-estimate-rolling", -6.0),
                        new TieredScenarioEstimateAdjuster(
                                new ArrayList<>(List.of(2071.0, 5870.0, 9139.0, 9499.0)),
                                new ArrayList<>(List.of(0.84, 1.14, 1.12, 0.94))),
                        new RoundingScenarioEstimateAdjuster(0.25))),
                new ArrayList<>(),
                1.7,
                61669.9);
    }
}
