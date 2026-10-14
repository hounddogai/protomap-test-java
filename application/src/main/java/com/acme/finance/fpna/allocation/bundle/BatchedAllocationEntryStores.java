package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedAllocationEntryStores {
    private BatchedAllocationEntryStores() {}

    public static BatchedAllocationEntryStore newMemoryBatchedAllocationEntryStore() {
        return new MemoryBatchedAllocationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedAllocationEntryStore newCachedBatchedAllocationEntryStore(BatchedAllocationEntryStore inner, int ttl, Clock clock) {
        return new CachedBatchedAllocationEntryStore(
                inner,
                Caches.<BatchedAllocationEntry>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedAllocationEntry> findBatchedAllocationEntries(BatchedAllocationEntryStore store, BatchedAllocationEntryQuery query) {
        return query.apply(store.list());
    }
}
