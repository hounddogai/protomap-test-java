package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedBillingSnapshotEngines {
    private CappedBillingSnapshotEngines() {}

    public static CappedBillingSnapshotEngine defaultCappedBillingSnapshotEngine() {
        return new CappedBillingSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredCappedBillingSnapshotAdjuster(
                                new ArrayList<>(List.of(2179.0, 2213.0, 4751.0, 9934.0)),
                                new ArrayList<>(List.of(0.98, 0.88, 1.14, 0.92))),
                        new PercentCappedBillingSnapshotAdjuster(23.7),
                        new MinimumCappedBillingSnapshotAdjuster(39.7),
                        new CappedBillingSnapshotFxRateOffsetAdjuster(0.81),
                        new CapCappedBillingSnapshotAdjuster(36383.0),
                        new TitleCappedBillingSnapshotAdjuster(new HashMap<>(Map.of("south", 0.83))))),
                new ArrayList<>(),
                1.9,
                16284.6);
    }
}
