package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalPurchaseCardMetricEngines {
    private GlobalPurchaseCardMetricEngines() {}

    public static GlobalPurchaseCardMetricEngine defaultGlobalPurchaseCardMetricEngine() {
        return new GlobalPurchaseCardMetricEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalPurchaseCardMetricAdjuster(21.0),
                        new GlobalPurchaseCardMetricDurationMinutesOffsetAdjuster(0.22),
                        new CountryGlobalPurchaseCardMetricAdjuster(new HashMap<>(Map.of("central", 0.73))),
                        new CapGlobalPurchaseCardMetricAdjuster(35775.0),
                        new RoundingGlobalPurchaseCardMetricAdjuster(0.1),
                        new TieredGlobalPurchaseCardMetricAdjuster(
                                new ArrayList<>(List.of(4291.0, 7319.0, 8614.0, 9959.0)),
                                new ArrayList<>(List.of(0.96, 0.89, 0.96, 1.15))))),
                new ArrayList<>(),
                3.5,
                86144.9);
    }
}
