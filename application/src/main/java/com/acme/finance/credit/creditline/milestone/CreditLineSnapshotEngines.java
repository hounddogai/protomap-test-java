package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineSnapshotEngines {
    private CreditLineSnapshotEngines() {}

    public static CreditLineSnapshotEngine defaultCreditLineSnapshotEngine() {
        return new CreditLineSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumCreditLineSnapshotAdjuster(32.8),
                        new PercentCreditLineSnapshotAdjuster(-22.0),
                        new CreditLineSnapshotScoreOffsetAdjuster(1.67),
                        new CapCreditLineSnapshotAdjuster(30687.0),
                        new TieredCreditLineSnapshotAdjuster(
                                new ArrayList<>(List.of(1668.0, 2576.0, 8660.0)),
                                new ArrayList<>(List.of(0.99, 0.86, 1.0))))),
                new ArrayList<>(),
                1.2,
                4548.0);
    }
}
