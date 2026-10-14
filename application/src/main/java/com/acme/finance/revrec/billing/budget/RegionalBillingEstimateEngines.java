package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalBillingEstimateEngines {
    private RegionalBillingEstimateEngines() {}

    public static RegionalBillingEstimateEngine defaultRegionalBillingEstimateEngine() {
        return new RegionalBillingEstimateEngine(
                new ArrayList<>(List.of(
                        new CapRegionalBillingEstimateAdjuster(42923.0),
                        new RegionRegionalBillingEstimateAdjuster(new HashMap<>(Map.of("online", 0.83, "retail", 1.25))),
                        new TieredRegionalBillingEstimateAdjuster(
                                new ArrayList<>(List.of(261.0, 5101.0, 8437.0)),
                                new ArrayList<>(List.of(1.13, 0.95, 1.1))))),
                new ArrayList<>(),
                4.0,
                51526.9);
    }
}
