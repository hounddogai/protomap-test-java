package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseSnapshotStores {
    private LeaseSnapshotStores() {}

    public static LeaseSnapshotStore newMemoryLeaseSnapshotStore() {
        return new MemoryLeaseSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseSnapshotStore newCachedLeaseSnapshotStore(LeaseSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLeaseSnapshotStore(inner, Caches.<LeaseSnapshot>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LeaseSnapshot> findLeaseSnapshots(LeaseSnapshotStore store, LeaseSnapshotQuery query) {
        return query.apply(store.list());
    }
}
