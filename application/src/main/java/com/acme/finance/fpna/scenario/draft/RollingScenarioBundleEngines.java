package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public final class RollingScenarioBundleEngines {
    private RollingScenarioBundleEngines() {}

    public static RollingScenarioBundleEngine defaultRollingScenarioBundleEngine() {
        return new RollingScenarioBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingScenarioBundleAdjuster(7.5),
                        new RoundingRollingScenarioBundleAdjuster(0.05),
                        new PercentRollingScenarioBundleAdjuster(22.6),
                        new TieredRollingScenarioBundleAdjuster(
                                new ArrayList<>(List.of(3836.0, 4831.0, 7014.0)),
                                new ArrayList<>(List.of(0.89, 1.01, 0.96))),
                        new CapRollingScenarioBundleAdjuster(32183.0))),
                new ArrayList<>(),
                3.5,
                75980.7);
    }
}
