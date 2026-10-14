package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDistributionTargetEngines {
    private PrimaryDistributionTargetEngines() {}

    public static PrimaryDistributionTargetEngine defaultPrimaryDistributionTargetEngine() {
        return new PrimaryDistributionTargetEngine(
                new ArrayList<>(List.of(
                        new PrimaryDistributionTargetMarginOffsetAdjuster(1.17),
                        new TieredPrimaryDistributionTargetAdjuster(
                                new ArrayList<>(List.of(7718.0, 7840.0, 8961.0)),
                                new ArrayList<>(List.of(0.89, 1.07, 0.85))),
                        new RoundingPrimaryDistributionTargetAdjuster(0.25),
                        new PercentPrimaryDistributionTargetAdjuster(-10.3),
                        new MinimumPrimaryDistributionTargetAdjuster(10.0))),
                new ArrayList<>(),
                1.7,
                46206.3);
    }
}
