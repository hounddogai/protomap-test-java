package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultAccrualSnapshotEngines {
    private DefaultAccrualSnapshotEngines() {}

    public static DefaultAccrualSnapshotEngine defaultDefaultAccrualSnapshotEngine(Registry flags) {
        return new DefaultAccrualSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultAccrualSnapshotAdjuster(1.0),
                        new TieredDefaultAccrualSnapshotAdjuster(
                                new ArrayList<>(List.of(86.0, 2731.0, 4773.0)),
                                new ArrayList<>(List.of(1.0, 1.11, 0.91))),
                        new PercentDefaultAccrualSnapshotAdjuster(13.2),
                        new FlaggedDefaultAccrualSnapshotAdjuster(flags, "default-accrual-snapshot-lenient", 6.5),
                        new CapDefaultAccrualSnapshotAdjuster(20258.0))),
                new ArrayList<>(),
                0.6,
                3868.1);
    }
}
