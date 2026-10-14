package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredDeferralSnapshotEngines {
    private TieredDeferralSnapshotEngines() {}

    public static TieredDeferralSnapshotEngine defaultTieredDeferralSnapshotEngine() {
        return new TieredDeferralSnapshotEngine(
                new ArrayList<>(List.of(
                        new NameTieredDeferralSnapshotAdjuster(
                                new HashMap<>(Map.of("central", 0.87, "west", 0.98, "online", 1.0))),
                        new MinimumTieredDeferralSnapshotAdjuster(12.8),
                        new PercentTieredDeferralSnapshotAdjuster(-17.4),
                        new RoundingTieredDeferralSnapshotAdjuster(0.1))),
                new ArrayList<>(),
                0.7,
                26535.8);
    }
}
