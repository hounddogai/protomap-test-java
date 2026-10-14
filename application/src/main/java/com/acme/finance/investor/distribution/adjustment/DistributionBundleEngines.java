package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionBundleEngines {
    private DistributionBundleEngines() {}

    public static DistributionBundleEngine defaultDistributionBundleEngine(Registry flags) {
        return new DistributionBundleEngine(
                new ArrayList<>(List.of(
                        new DistributionBundleRateOffsetAdjuster(1.73),
                        new UnitDistributionBundleAdjuster(new HashMap<>(Map.of("online", 0.8, "east", 0.97))),
                        new PercentDistributionBundleAdjuster(22.8),
                        new FlaggedDistributionBundleAdjuster(flags, "distribution-bundle-scheduled", 1.2),
                        new CapDistributionBundleAdjuster(10063.0),
                        new MinimumDistributionBundleAdjuster(38.3))),
                new ArrayList<>(),
                2.1,
                99828.3);
    }
}
