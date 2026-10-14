package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyDistributionEstimateEngines {
    private LegacyDistributionEstimateEngines() {}

    public static LegacyDistributionEstimateEngine defaultLegacyDistributionEstimateEngine(Registry flags) {
        return new LegacyDistributionEstimateEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyDistributionEstimateAdjuster(45.8),
                        new RoundingLegacyDistributionEstimateAdjuster(5.0),
                        new SourceLegacyDistributionEstimateAdjuster(
                                new HashMap<>(Map.of("south", 0.74, "north", 1.27, "online", 0.8))),
                        new CapLegacyDistributionEstimateAdjuster(10546.0),
                        new FlaggedLegacyDistributionEstimateAdjuster(flags, "legacy-distribution-estimate-pending", -3.6))),
                new ArrayList<>(),
                3.1,
                47108.9);
    }
}
