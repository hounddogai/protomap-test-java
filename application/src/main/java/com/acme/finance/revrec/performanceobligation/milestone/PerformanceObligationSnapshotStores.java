package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationSnapshotStores {
    private PerformanceObligationSnapshotStores() {}

    public static PerformanceObligationSnapshotStore newMemoryPerformanceObligationSnapshotStore() {
        return new MemoryPerformanceObligationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationSnapshotStore newCachedPerformanceObligationSnapshotStore(PerformanceObligationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationSnapshotStore(
                inner,
                Caches.<PerformanceObligationSnapshot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationSnapshot> findPerformanceObligationSnapshots(PerformanceObligationSnapshotStore store, PerformanceObligationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
