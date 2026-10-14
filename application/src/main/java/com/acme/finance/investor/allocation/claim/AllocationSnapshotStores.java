package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationSnapshotStores {
    private AllocationSnapshotStores() {}

    public static AllocationSnapshotStore newMemoryAllocationSnapshotStore() {
        return new MemoryAllocationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationSnapshotStore newCachedAllocationSnapshotStore(AllocationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedAllocationSnapshotStore(inner, Caches.<AllocationSnapshot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AllocationSnapshot> findAllocationSnapshots(AllocationSnapshotStore store, AllocationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
