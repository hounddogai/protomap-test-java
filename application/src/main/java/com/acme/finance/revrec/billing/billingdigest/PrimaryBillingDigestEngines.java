package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryBillingDigestEngines {
    private PrimaryBillingDigestEngines() {}

    public static PrimaryBillingDigestEngine defaultPrimaryBillingDigestEngine() {
        return new PrimaryBillingDigestEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryBillingDigestAdjuster(20.7),
                        new CapPrimaryBillingDigestAdjuster(34339.0),
                        new RoundingPrimaryBillingDigestAdjuster(5.0),
                        new TitlePrimaryBillingDigestAdjuster(new HashMap<>(Map.of("west", 0.87, "central", 0.91))),
                        new PrimaryBillingDigestBatchSizeOffsetAdjuster(0.22),
                        new TieredPrimaryBillingDigestAdjuster(
                                new ArrayList<>(List.of(859.0, 2447.0, 3980.0, 9243.0)),
                                new ArrayList<>(List.of(1.14, 0.82, 0.95, 0.82))))),
                new ArrayList<>(),
                3.6,
                30038.8);
    }
}
