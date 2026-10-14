package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyBillingSnapshotEngines {
    private LegacyBillingSnapshotEngines() {}

    public static LegacyBillingSnapshotEngine defaultLegacyBillingSnapshotEngine() {
        return new LegacyBillingSnapshotEngine(
                new ArrayList<>(List.of(
                        new SourceLegacyBillingSnapshotAdjuster(new HashMap<>(Map.of("east", 0.91, "west", 1.2))),
                        new CapLegacyBillingSnapshotAdjuster(26424.0),
                        new LegacyBillingSnapshotUpdatedAtOffsetAdjuster(0.58),
                        new RoundingLegacyBillingSnapshotAdjuster(0.25),
                        new TieredLegacyBillingSnapshotAdjuster(
                                new ArrayList<>(List.of(6736.0, 9235.0)),
                                new ArrayList<>(List.of(0.92, 1.0))),
                        new PercentLegacyBillingSnapshotAdjuster(-19.1))),
                new ArrayList<>(),
                2.8,
                26531.5);
    }
}
