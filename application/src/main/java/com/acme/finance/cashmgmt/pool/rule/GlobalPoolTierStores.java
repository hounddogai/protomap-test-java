package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPoolTierStores {
    private GlobalPoolTierStores() {}

    public static GlobalPoolTierStore newMemoryGlobalPoolTierStore() {
        return new MemoryGlobalPoolTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPoolTierStore newCachedGlobalPoolTierStore(GlobalPoolTierStore inner, int ttl, Clock clock) {
        return new CachedGlobalPoolTierStore(inner, Caches.<GlobalPoolTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<GlobalPoolTier> findGlobalPoolTiers(GlobalPoolTierStore store, GlobalPoolTierQuery query) {
        return query.apply(store.list());
    }
}
