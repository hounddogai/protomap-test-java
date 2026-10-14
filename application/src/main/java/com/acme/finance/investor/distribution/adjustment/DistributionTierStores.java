package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionTierStores {
    private DistributionTierStores() {}

    public static DistributionTierStore newMemoryDistributionTierStore() {
        return new MemoryDistributionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionTierStore newCachedDistributionTierStore(DistributionTierStore inner, int ttl, Clock clock) {
        return new CachedDistributionTierStore(inner, Caches.<DistributionTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DistributionTier> findDistributionTiers(DistributionTierStore store, DistributionTierQuery query) {
        return query.apply(store.list());
    }
}
