package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavManifestEngines {
    private NavManifestEngines() {}

    public static NavManifestEngine defaultNavManifestEngine() {
        return new NavManifestEngine(
                new ArrayList<>(List.of(
                        new CategoryNavManifestAdjuster(new HashMap<>(Map.of("south", 1.09))),
                        new RoundingNavManifestAdjuster(0.5),
                        new CapNavManifestAdjuster(40662.0))),
                new ArrayList<>(),
                2.6,
                47330.6);
    }
}
