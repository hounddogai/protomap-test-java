package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackDistributionVarianceEngines {
    private FallbackDistributionVarianceEngines() {}

    public static FallbackDistributionVarianceEngine defaultFallbackDistributionVarianceEngine(Registry flags) {
        return new FallbackDistributionVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackDistributionVarianceAdjuster(flags, "fallback-distribution-variance-scheduled", 3.5),
                        new PercentFallbackDistributionVarianceAdjuster(9.5),
                        new RoundingFallbackDistributionVarianceAdjuster(0.5),
                        new NameFallbackDistributionVarianceAdjuster(new HashMap<>(Map.of("retail", 0.85))),
                        new CapFallbackDistributionVarianceAdjuster(15535.0),
                        new TieredFallbackDistributionVarianceAdjuster(
                                new ArrayList<>(List.of(1292.0, 8129.0, 8307.0)),
                                new ArrayList<>(List.of(1.09, 1.09, 0.96))))),
                new ArrayList<>(),
                1.2,
                41199.4);
    }
}
