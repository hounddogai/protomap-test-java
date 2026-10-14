package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationVarianceStores {
    private AllocationVarianceStores() {}

    public static AllocationVarianceStore newMemoryAllocationVarianceStore() {
        return new MemoryAllocationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationVarianceStore newCachedAllocationVarianceStore(AllocationVarianceStore inner, int ttl, Clock clock) {
        return new CachedAllocationVarianceStore(inner, Caches.<AllocationVariance>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AllocationVariance> findAllocationVariances(AllocationVarianceStore store, AllocationVarianceQuery query) {
        return query.apply(store.list());
    }
}
