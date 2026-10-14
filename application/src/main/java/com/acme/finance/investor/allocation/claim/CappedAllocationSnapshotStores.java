package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAllocationSnapshotStores {
    private CappedAllocationSnapshotStores() {}

    public static CappedAllocationSnapshotStore newMemoryCappedAllocationSnapshotStore() {
        return new MemoryCappedAllocationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAllocationSnapshotStore newCachedCappedAllocationSnapshotStore(CappedAllocationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedCappedAllocationSnapshotStore(
                inner,
                Caches.<CappedAllocationSnapshot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedAllocationSnapshot> findCappedAllocationSnapshots(CappedAllocationSnapshotStore store, CappedAllocationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
