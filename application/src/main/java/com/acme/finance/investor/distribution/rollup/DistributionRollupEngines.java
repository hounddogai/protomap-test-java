package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DistributionRollupEngines {
    private DistributionRollupEngines() {}

    public static DistributionRollupEngine defaultDistributionRollupEngine(Registry flags) {
        return new DistributionRollupEngine(
                new ArrayList<>(List.of(
                        new TieredDistributionRollupAdjuster(
                                new ArrayList<>(List.of(108.0, 1057.0, 1440.0, 1861.0)),
                                new ArrayList<>(List.of(0.82, 0.99, 0.86, 0.97))),
                        new DistributionRollupFxRateOffsetAdjuster(1.42),
                        new RoundingDistributionRollupAdjuster(5.0),
                        new MinimumDistributionRollupAdjuster(2.1),
                        new CapDistributionRollupAdjuster(45517.0),
                        new FlaggedDistributionRollupAdjuster(flags, "distribution-rollup-default", -5.6))),
                new ArrayList<>(),
                3.6,
                89978.8);
    }
}
