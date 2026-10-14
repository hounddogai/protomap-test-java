package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionManifestEngines {
    private DistributionManifestEngines() {}

    public static DistributionManifestEngine defaultDistributionManifestEngine() {
        return new DistributionManifestEngine(
                new ArrayList<>(List.of(
                        new CapDistributionManifestAdjuster(45480.0),
                        new TieredDistributionManifestAdjuster(
                                new ArrayList<>(List.of(2173.0, 4164.0)),
                                new ArrayList<>(List.of(0.9, 0.9))),
                        new PercentDistributionManifestAdjuster(-10.2),
                        new TitleDistributionManifestAdjuster(new HashMap<>(Map.of("online", 1.31))))),
                new ArrayList<>(),
                4.4,
                3399.9);
    }
}
