package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPerformanceObligationTargetStores {
    private BatchedPerformanceObligationTargetStores() {}

    public static BatchedPerformanceObligationTargetStore newMemoryBatchedPerformanceObligationTargetStore() {
        return new MemoryBatchedPerformanceObligationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPerformanceObligationTargetStore newCachedBatchedPerformanceObligationTargetStore(BatchedPerformanceObligationTargetStore inner, int ttl, Clock clock) {
        return new CachedBatchedPerformanceObligationTargetStore(
                inner,
                Caches.<BatchedPerformanceObligationTarget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPerformanceObligationTarget> findBatchedPerformanceObligationTargets(BatchedPerformanceObligationTargetStore store, BatchedPerformanceObligationTargetQuery query) {
        return query.apply(store.list());
    }
}
