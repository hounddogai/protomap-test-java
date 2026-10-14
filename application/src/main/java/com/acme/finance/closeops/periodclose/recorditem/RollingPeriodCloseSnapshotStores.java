package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingPeriodCloseSnapshotStores {
    private RollingPeriodCloseSnapshotStores() {}

    public static RollingPeriodCloseSnapshotStore newMemoryRollingPeriodCloseSnapshotStore() {
        return new MemoryRollingPeriodCloseSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingPeriodCloseSnapshotStore newCachedRollingPeriodCloseSnapshotStore(RollingPeriodCloseSnapshotStore inner, int ttl, Clock clock) {
        return new CachedRollingPeriodCloseSnapshotStore(
                inner,
                Caches.<RollingPeriodCloseSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingPeriodCloseSnapshot> findRollingPeriodCloseSnapshots(RollingPeriodCloseSnapshotStore store, RollingPeriodCloseSnapshotQuery query) {
        return query.apply(store.list());
    }
}
