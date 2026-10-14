package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPlanVersionSlotStores {
    private BatchedPlanVersionSlotStores() {}

    public static BatchedPlanVersionSlotStore newMemoryBatchedPlanVersionSlotStore() {
        return new MemoryBatchedPlanVersionSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPlanVersionSlotStore newCachedBatchedPlanVersionSlotStore(BatchedPlanVersionSlotStore inner, int ttl, Clock clock) {
        return new CachedBatchedPlanVersionSlotStore(
                inner,
                Caches.<BatchedPlanVersionSlot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPlanVersionSlot> findBatchedPlanVersionSlots(BatchedPlanVersionSlotStore store, BatchedPlanVersionSlotQuery query) {
        return query.apply(store.list());
    }
}
