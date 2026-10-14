package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualSnapshotStores {
    private AccrualSnapshotStores() {}

    public static AccrualSnapshotStore newMemoryAccrualSnapshotStore() {
        return new MemoryAccrualSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualSnapshotStore newCachedAccrualSnapshotStore(AccrualSnapshotStore inner, int ttl, Clock clock) {
        return new CachedAccrualSnapshotStore(inner, Caches.<AccrualSnapshot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualSnapshot> findAccrualSnapshots(AccrualSnapshotStore store, AccrualSnapshotQuery query) {
        return query.apply(store.list());
    }
}
