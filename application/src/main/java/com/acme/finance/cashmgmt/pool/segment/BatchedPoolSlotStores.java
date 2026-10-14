package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPoolSlotStores {
    private BatchedPoolSlotStores() {}

    public static BatchedPoolSlotStore newMemoryBatchedPoolSlotStore() {
        return new MemoryBatchedPoolSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPoolSlotStore newCachedBatchedPoolSlotStore(BatchedPoolSlotStore inner, int ttl, Clock clock) {
        return new CachedBatchedPoolSlotStore(inner, Caches.<BatchedPoolSlot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BatchedPoolSlot> findBatchedPoolSlots(BatchedPoolSlotStore store, BatchedPoolSlotQuery query) {
        return query.apply(store.list());
    }
}
