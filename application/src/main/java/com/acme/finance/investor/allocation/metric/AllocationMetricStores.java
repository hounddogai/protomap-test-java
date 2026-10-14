package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationMetricStores {
    private AllocationMetricStores() {}

    public static AllocationMetricStore newMemoryAllocationMetricStore() {
        return new MemoryAllocationMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationMetricStore newCachedAllocationMetricStore(AllocationMetricStore inner, int ttl, Clock clock) {
        return new CachedAllocationMetricStore(inner, Caches.<AllocationMetric>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AllocationMetric> findAllocationMetrics(AllocationMetricStore store, AllocationMetricQuery query) {
        return query.apply(store.list());
    }
}
