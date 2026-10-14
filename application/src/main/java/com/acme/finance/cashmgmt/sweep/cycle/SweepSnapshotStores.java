package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepSnapshotStores {
    private SweepSnapshotStores() {}

    public static SweepSnapshotStore newMemorySweepSnapshotStore() {
        return new MemorySweepSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepSnapshotStore newCachedSweepSnapshotStore(SweepSnapshotStore inner, int ttl, Clock clock) {
        return new CachedSweepSnapshotStore(inner, Caches.<SweepSnapshot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SweepSnapshot> findSweepSnapshots(SweepSnapshotStore store, SweepSnapshotQuery query) {
        return query.apply(store.list());
    }
}
