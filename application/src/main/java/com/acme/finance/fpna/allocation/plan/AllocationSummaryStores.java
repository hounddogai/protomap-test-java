package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationSummaryStores {
    private AllocationSummaryStores() {}

    public static AllocationSummaryStore newMemoryAllocationSummaryStore() {
        return new MemoryAllocationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationSummaryStore newCachedAllocationSummaryStore(AllocationSummaryStore inner, int ttl, Clock clock) {
        return new CachedAllocationSummaryStore(inner, Caches.<AllocationSummary>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AllocationSummary> findAllocationSummaries(AllocationSummaryStore store, AllocationSummaryQuery query) {
        return query.apply(store.list());
    }
}
