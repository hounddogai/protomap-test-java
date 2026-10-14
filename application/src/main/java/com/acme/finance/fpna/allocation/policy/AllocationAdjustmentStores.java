package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationAdjustmentStores {
    private AllocationAdjustmentStores() {}

    public static AllocationAdjustmentStore newMemoryAllocationAdjustmentStore() {
        return new MemoryAllocationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationAdjustmentStore newCachedAllocationAdjustmentStore(AllocationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedAllocationAdjustmentStore(
                inner,
                Caches.<AllocationAdjustment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AllocationAdjustment> findAllocationAdjustments(AllocationAdjustmentStore store, AllocationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
