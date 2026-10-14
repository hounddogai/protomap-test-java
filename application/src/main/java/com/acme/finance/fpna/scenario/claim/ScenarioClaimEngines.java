package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioClaimEngines {
    private ScenarioClaimEngines() {}

    public static ScenarioClaimEngine defaultScenarioClaimEngine(Registry flags) {
        return new ScenarioClaimEngine(
                new ArrayList<>(List.of(
                        new TieredScenarioClaimAdjuster(
                                new ArrayList<>(List.of(6272.0, 7224.0)),
                                new ArrayList<>(List.of(1.05, 0.93))),
                        new MinimumScenarioClaimAdjuster(28.1),
                        new FlaggedScenarioClaimAdjuster(flags, "scenario-claim-tiered", 0.0),
                        new RoundingScenarioClaimAdjuster(1.0))),
                new ArrayList<>(),
                3.5,
                4052.0);
    }
}
