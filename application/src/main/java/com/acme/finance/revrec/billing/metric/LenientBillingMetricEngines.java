package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientBillingMetricEngines {
    private LenientBillingMetricEngines() {}

    public static LenientBillingMetricEngine defaultLenientBillingMetricEngine() {
        return new LenientBillingMetricEngine(
                new ArrayList<>(List.of(
                        new CountryLenientBillingMetricAdjuster(
                                new HashMap<>(Map.of("retail", 0.96, "north", 1.3, "west", 1.35))),
                        new LenientBillingMetricQuantityOffsetAdjuster(1.43),
                        new RoundingLenientBillingMetricAdjuster(0.1),
                        new CapLenientBillingMetricAdjuster(38084.0),
                        new PercentLenientBillingMetricAdjuster(-17.6),
                        new TieredLenientBillingMetricAdjuster(
                                new ArrayList<>(List.of(4074.0, 5028.0, 7295.0)),
                                new ArrayList<>(List.of(1.09, 0.97, 0.95))))),
                new ArrayList<>(),
                1.8,
                55071.0);
    }
}
