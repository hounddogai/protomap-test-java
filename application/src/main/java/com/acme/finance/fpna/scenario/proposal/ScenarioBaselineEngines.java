package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioBaselineEngines {
    private ScenarioBaselineEngines() {}

    public static ScenarioBaselineEngine defaultScenarioBaselineEngine(Registry flags) {
        return new ScenarioBaselineEngine(
                new ArrayList<>(List.of(
                        new ScenarioBaselineMarginOffsetAdjuster(1.9),
                        new TieredScenarioBaselineAdjuster(
                                new ArrayList<>(List.of(2189.0, 4212.0, 6403.0)),
                                new ArrayList<>(List.of(0.96, 0.95, 1.19))),
                        new RoundingScenarioBaselineAdjuster(0.5),
                        new FlaggedScenarioBaselineAdjuster(flags, "scenario-baseline-legacy", 0.0))),
                new ArrayList<>(),
                4.7,
                51693.5);
    }
}
