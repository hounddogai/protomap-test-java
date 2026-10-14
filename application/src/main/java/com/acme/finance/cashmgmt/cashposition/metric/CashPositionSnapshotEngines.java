package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionSnapshotEngines {
    private CashPositionSnapshotEngines() {}

    public static CashPositionSnapshotEngine defaultCashPositionSnapshotEngine() {
        return new CashPositionSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredCashPositionSnapshotAdjuster(
                                new ArrayList<>(List.of(2300.0, 3459.0, 4471.0, 9070.0)),
                                new ArrayList<>(List.of(1.1, 1.15, 1.18, 0.88))),
                        new CapCashPositionSnapshotAdjuster(47541.0),
                        new CashPositionSnapshotBatchSizeOffsetAdjuster(0.24))),
                new ArrayList<>(),
                0.1,
                3593.5);
    }
}
