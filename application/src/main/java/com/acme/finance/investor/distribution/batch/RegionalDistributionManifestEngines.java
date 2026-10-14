package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public final class RegionalDistributionManifestEngines {
    private RegionalDistributionManifestEngines() {}

    public static RegionalDistributionManifestEngine defaultRegionalDistributionManifestEngine() {
        return new RegionalDistributionManifestEngine(
                new ArrayList<>(List.of(
                        new CapRegionalDistributionManifestAdjuster(1982.0),
                        new MinimumRegionalDistributionManifestAdjuster(25.2),
                        new RegionalDistributionManifestBatchSizeOffsetAdjuster(0.27))),
                new ArrayList<>(),
                0.0,
                37627.7);
    }
}
