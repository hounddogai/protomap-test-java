package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public final class BillingBundleEngines {
    private BillingBundleEngines() {}

    public static BillingBundleEngine defaultBillingBundleEngine() {
        return new BillingBundleEngine(
                new ArrayList<>(List.of(
                        new RoundingBillingBundleAdjuster(1.0),
                        new CapBillingBundleAdjuster(22491.0),
                        new BillingBundleMinimumOffsetAdjuster(1.79),
                        new MinimumBillingBundleAdjuster(38.9),
                        new PercentBillingBundleAdjuster(-25.0))),
                new ArrayList<>(),
                0.1,
                43041.7);
    }
}
