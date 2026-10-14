package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPerformanceObligationExceptionStores {
    private BatchedPerformanceObligationExceptionStores() {}

    public static BatchedPerformanceObligationExceptionStore newMemoryBatchedPerformanceObligationExceptionStore() {
        return new MemoryBatchedPerformanceObligationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPerformanceObligationExceptionStore newCachedBatchedPerformanceObligationExceptionStore(BatchedPerformanceObligationExceptionStore inner, int ttl, Clock clock) {
        return new CachedBatchedPerformanceObligationExceptionStore(
                inner,
                Caches.<BatchedPerformanceObligationException>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPerformanceObligationException> findBatchedPerformanceObligationExceptions(BatchedPerformanceObligationExceptionStore store, BatchedPerformanceObligationExceptionQuery query) {
        return query.apply(store.list());
    }
}
