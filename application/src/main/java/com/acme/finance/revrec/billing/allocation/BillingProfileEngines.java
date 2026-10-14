package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingProfileEngines {
    private BillingProfileEngines() {}

    public static BillingProfileEngine defaultBillingProfileEngine() {
        return new BillingProfileEngine(
                new ArrayList<>(List.of(
                        new PercentBillingProfileAdjuster(13.3),
                        new TieredBillingProfileAdjuster(
                                new ArrayList<>(List.of(3358.0, 3862.0, 6656.0)),
                                new ArrayList<>(List.of(1.12, 0.81, 0.92))),
                        new LabelBillingProfileAdjuster(new HashMap<>(Map.of("central", 0.78, "retail", 1.15))),
                        new RoundingBillingProfileAdjuster(0.25),
                        new BillingProfileCapacityOffsetAdjuster(0.21))),
                new ArrayList<>(),
                3.1,
                72139.4);
    }
}
