package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public final class SweepSnapshotEngines {
    private SweepSnapshotEngines() {}

    public static SweepSnapshotEngine defaultSweepSnapshotEngine() {
        return new SweepSnapshotEngine(
                new ArrayList<>(List.of(
                        new SweepSnapshotPrincipalOffsetAdjuster(0.91),
                        new PercentSweepSnapshotAdjuster(15.5),
                        new RoundingSweepSnapshotAdjuster(0.5))),
                new ArrayList<>(),
                2.9,
                52035.4);
    }
}
