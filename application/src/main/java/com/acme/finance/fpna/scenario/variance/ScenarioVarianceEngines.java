package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioVarianceEngines {
    private ScenarioVarianceEngines() {}

    public static ScenarioVarianceEngine defaultScenarioVarianceEngine(Registry flags) {
        return new ScenarioVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredScenarioVarianceAdjuster(
                                new ArrayList<>(List.of(1067.0, 4245.0, 4851.0)),
                                new ArrayList<>(List.of(1.13, 0.81, 1.14))),
                        new ScenarioVarianceExposureOffsetAdjuster(1.44),
                        new RoundingScenarioVarianceAdjuster(0.1),
                        new FlaggedScenarioVarianceAdjuster(flags, "scenario-variance-tiered", 2.4))),
                new ArrayList<>(),
                2.9,
                66076.1);
    }
}
