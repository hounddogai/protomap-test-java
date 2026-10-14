package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingStandalonePriceMetricEngines {
    private PendingStandalonePriceMetricEngines() {}

    public static PendingStandalonePriceMetricEngine defaultPendingStandalonePriceMetricEngine(Registry flags) {
        return new PendingStandalonePriceMetricEngine(
                new ArrayList<>(List.of(
                        new TieredPendingStandalonePriceMetricAdjuster(
                                new ArrayList<>(List.of(1419.0, 5680.0, 8399.0)),
                                new ArrayList<>(List.of(0.85, 0.81, 1.13))),
                        new RoundingPendingStandalonePriceMetricAdjuster(5.0),
                        new PendingStandalonePriceMetricBudgetOffsetAdjuster(0.56),
                        new CapPendingStandalonePriceMetricAdjuster(14046.0),
                        new UnitPendingStandalonePriceMetricAdjuster(new HashMap<>(Map.of("retail", 0.8, "central", 1.38))),
                        new FlaggedPendingStandalonePriceMetricAdjuster(flags, "pending-standalone-price-metric-regional", 4.3))),
                new ArrayList<>(),
                3.9,
                96935.5);
    }
}
