package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolTierStores {
    private PoolTierStores() {}

    public static PoolTierStore newMemoryPoolTierStore() {
        return new MemoryPoolTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolTierStore newCachedPoolTierStore(PoolTierStore inner, int ttl, Clock clock) {
        return new CachedPoolTierStore(inner, Caches.<PoolTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PoolTier> findPoolTiers(PoolTierStore store, PoolTierQuery query) {
        return query.apply(store.list());
    }
}
