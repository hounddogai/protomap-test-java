package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public final class BillingForecastEngines {
    private BillingForecastEngines() {}

    public static BillingForecastEngine defaultBillingForecastEngine() {
        return new BillingForecastEngine(
                new ArrayList<>(List.of(
                        new PercentBillingForecastAdjuster(6.2),
                        new TieredBillingForecastAdjuster(
                                new ArrayList<>(List.of(5641.0, 5937.0, 9998.0)),
                                new ArrayList<>(List.of(1.04, 1.09, 1.13))),
                        new CapBillingForecastAdjuster(6515.0))),
                new ArrayList<>(),
                3.5,
                16805.4);
    }
}
