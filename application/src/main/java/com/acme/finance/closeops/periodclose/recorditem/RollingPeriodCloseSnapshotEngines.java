package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class RollingPeriodCloseSnapshotEngines {
    private RollingPeriodCloseSnapshotEngines() {}

    public static RollingPeriodCloseSnapshotEngine defaultRollingPeriodCloseSnapshotEngine() {
        return new RollingPeriodCloseSnapshotEngine(
                new ArrayList<>(List.of(
                        new CapRollingPeriodCloseSnapshotAdjuster(4854.0),
                        new RoundingRollingPeriodCloseSnapshotAdjuster(0.25),
                        new PercentRollingPeriodCloseSnapshotAdjuster(-16.8),
                        new MinimumRollingPeriodCloseSnapshotAdjuster(1.3))),
                new ArrayList<>(),
                0.2,
                80473.6);
    }
}
