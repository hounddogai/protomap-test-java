package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolEstimateStores {
    private PoolEstimateStores() {}

    public static PoolEstimateStore newMemoryPoolEstimateStore() {
        return new MemoryPoolEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolEstimateStore newCachedPoolEstimateStore(PoolEstimateStore inner, int ttl, Clock clock) {
        return new CachedPoolEstimateStore(inner, Caches.<PoolEstimate>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolEstimate> findPoolEstimates(PoolEstimateStore store, PoolEstimateQuery query) {
        return query.apply(store.list());
    }
}
