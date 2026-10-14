package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationBatchStores {
    private AllocationBatchStores() {}

    public static AllocationBatchStore newMemoryAllocationBatchStore() {
        return new MemoryAllocationBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationBatchStore newCachedAllocationBatchStore(AllocationBatchStore inner, int ttl, Clock clock) {
        return new CachedAllocationBatchStore(inner, Caches.<AllocationBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AllocationBatch> findAllocationBatches(AllocationBatchStore store, AllocationBatchQuery query) {
        return query.apply(store.list());
    }
}
