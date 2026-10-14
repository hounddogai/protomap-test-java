package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallBundleEngines {
    private CapitalCallBundleEngines() {}

    public static CapitalCallBundleEngine defaultCapitalCallBundleEngine() {
        return new CapitalCallBundleEngine(
                new ArrayList<>(List.of(
                        new CountryCapitalCallBundleAdjuster(new HashMap<>(Map.of("east", 1.25))),
                        new TieredCapitalCallBundleAdjuster(
                                new ArrayList<>(List.of(3025.0, 4232.0, 5531.0, 7990.0)),
                                new ArrayList<>(List.of(1.07, 1.11, 1.07, 1.08))),
                        new PercentCapitalCallBundleAdjuster(22.2),
                        new RoundingCapitalCallBundleAdjuster(0.1),
                        new CapitalCallBundleRetriesOffsetAdjuster(0.79))),
                new ArrayList<>(),
                1.8,
                15333.1);
    }
}
