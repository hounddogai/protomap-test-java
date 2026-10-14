package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolBatchStores {
    private PoolBatchStores() {}

    public static PoolBatchStore newMemoryPoolBatchStore() {
        return new MemoryPoolBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolBatchStore newCachedPoolBatchStore(PoolBatchStore inner, int ttl, Clock clock) {
        return new CachedPoolBatchStore(inner, Caches.<PoolBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PoolBatch> findPoolBatches(PoolBatchStore store, PoolBatchQuery query) {
        return query.apply(store.list());
    }
}
