package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedNexusCycleStores {
    private BatchedNexusCycleStores() {}

    public static BatchedNexusCycleStore newMemoryBatchedNexusCycleStore() {
        return new MemoryBatchedNexusCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedNexusCycleStore newCachedBatchedNexusCycleStore(BatchedNexusCycleStore inner, int ttl, Clock clock) {
        return new CachedBatchedNexusCycleStore(inner, Caches.<BatchedNexusCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BatchedNexusCycle> findBatchedNexusCycles(BatchedNexusCycleStore store, BatchedNexusCycleQuery query) {
        return query.apply(store.list());
    }
}
