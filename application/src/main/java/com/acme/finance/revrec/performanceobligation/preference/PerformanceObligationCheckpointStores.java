package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationCheckpointStores {
    private PerformanceObligationCheckpointStores() {}

    public static PerformanceObligationCheckpointStore newMemoryPerformanceObligationCheckpointStore() {
        return new MemoryPerformanceObligationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationCheckpointStore newCachedPerformanceObligationCheckpointStore(PerformanceObligationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationCheckpointStore(
                inner,
                Caches.<PerformanceObligationCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationCheckpoint> findPerformanceObligationCheckpoints(PerformanceObligationCheckpointStore store, PerformanceObligationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
