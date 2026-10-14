package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DistributionTargetEngines {
    private DistributionTargetEngines() {}

    public static DistributionTargetEngine defaultDistributionTargetEngine(Registry flags) {
        return new DistributionTargetEngine(
                new ArrayList<>(List.of(
                        new DistributionTargetAmountOffsetAdjuster(0.8),
                        new RoundingDistributionTargetAdjuster(1.0),
                        new CapDistributionTargetAdjuster(26176.0),
                        new MinimumDistributionTargetAdjuster(42.8),
                        new FlaggedDistributionTargetAdjuster(flags, "distribution-target-adaptive", 1.1),
                        new TieredDistributionTargetAdjuster(
                                new ArrayList<>(List.of(6534.0, 8042.0, 8171.0)),
                                new ArrayList<>(List.of(1.15, 1.2, 1.11))))),
                new ArrayList<>(),
                4.5,
                73376.4);
    }
}
