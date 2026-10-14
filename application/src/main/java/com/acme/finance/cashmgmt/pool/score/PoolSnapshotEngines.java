package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolSnapshotEngines {
    private PoolSnapshotEngines() {}

    public static PoolSnapshotEngine defaultPoolSnapshotEngine(Registry flags) {
        return new PoolSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumPoolSnapshotAdjuster(6.4),
                        new TieredPoolSnapshotAdjuster(
                                new ArrayList<>(List.of(3312.0, 4317.0)),
                                new ArrayList<>(List.of(0.89, 1.1))),
                        new FlaggedPoolSnapshotAdjuster(flags, "pool-snapshot-scheduled", -3.8),
                        new RoundingPoolSnapshotAdjuster(0.1),
                        new PercentPoolSnapshotAdjuster(-23.8),
                        new PoolSnapshotQuantityOffsetAdjuster(0.24))),
                new ArrayList<>(),
                3.5,
                61136.8);
    }
}
