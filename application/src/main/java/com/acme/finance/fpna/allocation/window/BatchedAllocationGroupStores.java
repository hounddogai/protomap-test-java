package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedAllocationGroupStores {
    private BatchedAllocationGroupStores() {}

    public static BatchedAllocationGroupStore newMemoryBatchedAllocationGroupStore() {
        return new MemoryBatchedAllocationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedAllocationGroupStore newCachedBatchedAllocationGroupStore(BatchedAllocationGroupStore inner, int ttl, Clock clock) {
        return new CachedBatchedAllocationGroupStore(
                inner,
                Caches.<BatchedAllocationGroup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedAllocationGroup> findBatchedAllocationGroups(BatchedAllocationGroupStore store, BatchedAllocationGroupQuery query) {
        return query.apply(store.list());
    }
}
