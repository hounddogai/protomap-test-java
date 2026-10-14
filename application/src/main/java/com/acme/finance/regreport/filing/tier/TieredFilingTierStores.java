package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredFilingTierStores {
    private TieredFilingTierStores() {}

    public static TieredFilingTierStore newMemoryTieredFilingTierStore() {
        return new MemoryTieredFilingTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredFilingTierStore newCachedTieredFilingTierStore(TieredFilingTierStore inner, int ttl, Clock clock) {
        return new CachedTieredFilingTierStore(inner, Caches.<TieredFilingTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TieredFilingTier> findTieredFilingTiers(TieredFilingTierStore store, TieredFilingTierQuery query) {
        return query.apply(store.list());
    }
}
