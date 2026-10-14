package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPurchaseCardBundleEngines {
    private ScheduledPurchaseCardBundleEngines() {}

    public static ScheduledPurchaseCardBundleEngine defaultScheduledPurchaseCardBundleEngine() {
        return new ScheduledPurchaseCardBundleEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledPurchaseCardBundleAdjuster(0.05),
                        new ScheduledPurchaseCardBundleRevisionOffsetAdjuster(0.97),
                        new TieredScheduledPurchaseCardBundleAdjuster(
                                new ArrayList<>(List.of(5700.0, 6294.0, 7505.0, 9685.0)),
                                new ArrayList<>(List.of(1.04, 1.17, 0.92, 0.98))),
                        new MinimumScheduledPurchaseCardBundleAdjuster(35.7),
                        new UnitScheduledPurchaseCardBundleAdjuster(
                                new HashMap<>(Map.of("online", 0.94, "retail", 0.78, "east", 0.76))))),
                new ArrayList<>(),
                4.1,
                52736.8);
    }
}
