package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionBundleStores {
    private DistributionBundleStores() {}

    public static DistributionBundleStore newMemoryDistributionBundleStore() {
        return new MemoryDistributionBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionBundleStore newCachedDistributionBundleStore(DistributionBundleStore inner, int ttl, Clock clock) {
        return new CachedDistributionBundleStore(inner, Caches.<DistributionBundle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DistributionBundle> findDistributionBundles(DistributionBundleStore store, DistributionBundleQuery query) {
        return query.apply(store.list());
    }
}
