package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultDistributionOverrideStores {
    private DefaultDistributionOverrideStores() {}

    public static DefaultDistributionOverrideStore newMemoryDefaultDistributionOverrideStore() {
        return new MemoryDefaultDistributionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultDistributionOverrideStore newCachedDefaultDistributionOverrideStore(DefaultDistributionOverrideStore inner, int ttl, Clock clock) {
        return new CachedDefaultDistributionOverrideStore(
                inner,
                Caches.<DefaultDistributionOverride>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultDistributionOverride> findDefaultDistributionOverrides(DefaultDistributionOverrideStore store, DefaultDistributionOverrideQuery query) {
        return query.apply(store.list());
    }
}
