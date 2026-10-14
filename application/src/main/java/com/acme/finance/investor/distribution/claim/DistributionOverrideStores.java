package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionOverrideStores {
    private DistributionOverrideStores() {}

    public static DistributionOverrideStore newMemoryDistributionOverrideStore() {
        return new MemoryDistributionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionOverrideStore newCachedDistributionOverrideStore(DistributionOverrideStore inner, int ttl, Clock clock) {
        return new CachedDistributionOverrideStore(
                inner,
                Caches.<DistributionOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DistributionOverride> findDistributionOverrides(DistributionOverrideStore store, DistributionOverrideQuery query) {
        return query.apply(store.list());
    }
}
