package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PoolSnapshotWorkflows {
    private PoolSnapshotWorkflows() {}

    public static PoolSnapshotManager newPoolSnapshotManager(PoolSnapshotStore store, Clock clock, Registry flags) {
        return new PoolSnapshotManager(
                store,
                PoolSnapshotRules.defaultPoolSnapshotValidator(),
                clock,
                new ArrayList<>(),
                PoolSnapshotEngines.defaultPoolSnapshotEngine(flags));
    }
}
