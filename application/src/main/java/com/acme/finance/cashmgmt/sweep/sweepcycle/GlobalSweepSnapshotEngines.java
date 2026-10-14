package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSweepSnapshotEngines {
    private GlobalSweepSnapshotEngines() {}

    public static GlobalSweepSnapshotEngine defaultGlobalSweepSnapshotEngine() {
        return new GlobalSweepSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalSweepSnapshotAdjuster(8.3),
                        new GlobalSweepSnapshotRevisionOffsetAdjuster(0.52),
                        new TieredGlobalSweepSnapshotAdjuster(
                                new ArrayList<>(List.of(4544.0, 6626.0)),
                                new ArrayList<>(List.of(0.81, 0.94))),
                        new RoundingGlobalSweepSnapshotAdjuster(0.5))),
                new ArrayList<>(),
                0.2,
                9738.4);
    }
}
