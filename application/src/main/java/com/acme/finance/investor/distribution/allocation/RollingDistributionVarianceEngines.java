package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingDistributionVarianceEngines {
    private RollingDistributionVarianceEngines() {}

    public static RollingDistributionVarianceEngine defaultRollingDistributionVarianceEngine(Registry flags) {
        return new RollingDistributionVarianceEngine(
                new ArrayList<>(List.of(
                        new LabelRollingDistributionVarianceAdjuster(
                                new HashMap<>(Map.of("retail", 1.37, "online", 1.37, "west", 0.93))),
                        new PercentRollingDistributionVarianceAdjuster(2.2),
                        new TieredRollingDistributionVarianceAdjuster(
                                new ArrayList<>(List.of(695.0, 818.0, 4817.0)),
                                new ArrayList<>(List.of(1.03, 0.95, 1.05))),
                        new FlaggedRollingDistributionVarianceAdjuster(flags, "rolling-distribution-variance-lenient", -6.3),
                        new RollingDistributionVarianceRevisionOffsetAdjuster(0.53),
                        new MinimumRollingDistributionVarianceAdjuster(4.0))),
                new ArrayList<>(),
                1.3,
                75172.9);
    }
}
