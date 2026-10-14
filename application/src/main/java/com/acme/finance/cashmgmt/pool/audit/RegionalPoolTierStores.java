package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalPoolTierStores {
    private RegionalPoolTierStores() {}

    public static RegionalPoolTierStore newMemoryRegionalPoolTierStore() {
        return new MemoryRegionalPoolTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalPoolTierStore newCachedRegionalPoolTierStore(RegionalPoolTierStore inner, int ttl, Clock clock) {
        return new CachedRegionalPoolTierStore(inner, Caches.<RegionalPoolTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RegionalPoolTier> findRegionalPoolTiers(RegionalPoolTierStore store, RegionalPoolTierQuery query) {
        return query.apply(store.list());
    }
}
