package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolSnapshotStores {
    private PoolSnapshotStores() {}

    public static PoolSnapshotStore newMemoryPoolSnapshotStore() {
        return new MemoryPoolSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolSnapshotStore newCachedPoolSnapshotStore(PoolSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPoolSnapshotStore(inner, Caches.<PoolSnapshot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolSnapshot> findPoolSnapshots(PoolSnapshotStore store, PoolSnapshotQuery query) {
        return query.apply(store.list());
    }
}
