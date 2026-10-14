package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDistributionOverrideStores {
    private StrictDistributionOverrideStores() {}

    public static StrictDistributionOverrideStore newMemoryStrictDistributionOverrideStore() {
        return new MemoryStrictDistributionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDistributionOverrideStore newCachedStrictDistributionOverrideStore(StrictDistributionOverrideStore inner, int ttl, Clock clock) {
        return new CachedStrictDistributionOverrideStore(
                inner,
                Caches.<StrictDistributionOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictDistributionOverride> findStrictDistributionOverrides(StrictDistributionOverrideStore store, StrictDistributionOverrideQuery query) {
        return query.apply(store.list());
    }
}
