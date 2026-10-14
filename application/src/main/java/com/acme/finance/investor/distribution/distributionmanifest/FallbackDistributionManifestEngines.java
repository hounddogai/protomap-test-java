package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackDistributionManifestEngines {
    private FallbackDistributionManifestEngines() {}

    public static FallbackDistributionManifestEngine defaultFallbackDistributionManifestEngine(Registry flags) {
        return new FallbackDistributionManifestEngine(
                new ArrayList<>(List.of(
                        new CapFallbackDistributionManifestAdjuster(39049.0),
                        new NameFallbackDistributionManifestAdjuster(new HashMap<>(Map.of("west", 0.92))),
                        new FlaggedFallbackDistributionManifestAdjuster(flags, "fallback-distribution-manifest-default", 5.5),
                        new RoundingFallbackDistributionManifestAdjuster(5.0),
                        new MinimumFallbackDistributionManifestAdjuster(9.6),
                        new FallbackDistributionManifestAttemptsOffsetAdjuster(1.93))),
                new ArrayList<>(),
                4.8,
                46093.3);
    }
}
