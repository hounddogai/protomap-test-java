package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolThresholdStores {
    private PoolThresholdStores() {}

    public static PoolThresholdStore newMemoryPoolThresholdStore() {
        return new MemoryPoolThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolThresholdStore newCachedPoolThresholdStore(PoolThresholdStore inner, int ttl, Clock clock) {
        return new CachedPoolThresholdStore(inner, Caches.<PoolThreshold>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PoolThreshold> findPoolThresholds(PoolThresholdStore store, PoolThresholdQuery query) {
        return query.apply(store.list());
    }
}
