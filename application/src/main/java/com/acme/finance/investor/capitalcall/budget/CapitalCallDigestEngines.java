package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallDigestEngines {
    private CapitalCallDigestEngines() {}

    public static CapitalCallDigestEngine defaultCapitalCallDigestEngine() {
        return new CapitalCallDigestEngine(
                new ArrayList<>(List.of(
                        new RegionCapitalCallDigestAdjuster(new HashMap<>(Map.of("retail", 1.11))),
                        new MinimumCapitalCallDigestAdjuster(37.0),
                        new TieredCapitalCallDigestAdjuster(
                                new ArrayList<>(List.of(994.0, 1903.0, 5243.0, 6820.0)),
                                new ArrayList<>(List.of(1.17, 0.89, 0.98, 0.83))))),
                new ArrayList<>(),
                0.2,
                97628.0);
    }
}
