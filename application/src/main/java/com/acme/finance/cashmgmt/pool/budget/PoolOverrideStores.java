package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolOverrideStores {
    private PoolOverrideStores() {}

    public static PoolOverrideStore newMemoryPoolOverrideStore() {
        return new MemoryPoolOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolOverrideStore newCachedPoolOverrideStore(PoolOverrideStore inner, int ttl, Clock clock) {
        return new CachedPoolOverrideStore(inner, Caches.<PoolOverride>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolOverride> findPoolOverrides(PoolOverrideStore store, PoolOverrideQuery query) {
        return query.apply(store.list());
    }
}
