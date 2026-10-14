package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolBaselineStores {
    private PoolBaselineStores() {}

    public static PoolBaselineStore newMemoryPoolBaselineStore() {
        return new MemoryPoolBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolBaselineStore newCachedPoolBaselineStore(PoolBaselineStore inner, int ttl, Clock clock) {
        return new CachedPoolBaselineStore(inner, Caches.<PoolBaseline>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PoolBaseline> findPoolBaselines(PoolBaselineStore store, PoolBaselineQuery query) {
        return query.apply(store.list());
    }
}
