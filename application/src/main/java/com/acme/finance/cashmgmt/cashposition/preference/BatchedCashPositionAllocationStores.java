package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCashPositionAllocationStores {
    private BatchedCashPositionAllocationStores() {}

    public static BatchedCashPositionAllocationStore newMemoryBatchedCashPositionAllocationStore() {
        return new MemoryBatchedCashPositionAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCashPositionAllocationStore newCachedBatchedCashPositionAllocationStore(BatchedCashPositionAllocationStore inner, int ttl, Clock clock) {
        return new CachedBatchedCashPositionAllocationStore(
                inner,
                Caches.<BatchedCashPositionAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCashPositionAllocation> findBatchedCashPositionAllocations(BatchedCashPositionAllocationStore store, BatchedCashPositionAllocationQuery query) {
        return query.apply(store.list());
    }
}
