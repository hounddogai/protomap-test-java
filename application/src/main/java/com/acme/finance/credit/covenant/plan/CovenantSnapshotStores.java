package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantSnapshotStores {
    private CovenantSnapshotStores() {}

    public static CovenantSnapshotStore newMemoryCovenantSnapshotStore() {
        return new MemoryCovenantSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantSnapshotStore newCachedCovenantSnapshotStore(CovenantSnapshotStore inner, int ttl, Clock clock) {
        return new CachedCovenantSnapshotStore(inner, Caches.<CovenantSnapshot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CovenantSnapshot> findCovenantSnapshots(CovenantSnapshotStore store, CovenantSnapshotQuery query) {
        return query.apply(store.list());
    }
}
