package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPerformanceObligationCycleStores {
    private BatchedPerformanceObligationCycleStores() {}

    public static BatchedPerformanceObligationCycleStore newMemoryBatchedPerformanceObligationCycleStore() {
        return new MemoryBatchedPerformanceObligationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPerformanceObligationCycleStore newCachedBatchedPerformanceObligationCycleStore(BatchedPerformanceObligationCycleStore inner, int ttl, Clock clock) {
        return new CachedBatchedPerformanceObligationCycleStore(
                inner,
                Caches.<BatchedPerformanceObligationCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPerformanceObligationCycle> findBatchedPerformanceObligationCycles(BatchedPerformanceObligationCycleStore store, BatchedPerformanceObligationCycleQuery query) {
        return query.apply(store.list());
    }
}
