package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationAllocationStores {
    private PerformanceObligationAllocationStores() {}

    public static PerformanceObligationAllocationStore newMemoryPerformanceObligationAllocationStore() {
        return new MemoryPerformanceObligationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationAllocationStore newCachedPerformanceObligationAllocationStore(PerformanceObligationAllocationStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationAllocationStore(
                inner,
                Caches.<PerformanceObligationAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationAllocation> findPerformanceObligationAllocations(PerformanceObligationAllocationStore store, PerformanceObligationAllocationQuery query) {
        return query.apply(store.list());
    }
}
