package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationEstimateStores {
    private AllocationEstimateStores() {}

    public static AllocationEstimateStore newMemoryAllocationEstimateStore() {
        return new MemoryAllocationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationEstimateStore newCachedAllocationEstimateStore(AllocationEstimateStore inner, int ttl, Clock clock) {
        return new CachedAllocationEstimateStore(inner, Caches.<AllocationEstimate>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationEstimate> findAllocationEstimates(AllocationEstimateStore store, AllocationEstimateQuery query) {
        return query.apply(store.list());
    }
}
