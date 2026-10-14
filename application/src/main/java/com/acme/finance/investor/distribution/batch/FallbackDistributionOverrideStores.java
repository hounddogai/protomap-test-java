package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDistributionOverrideStores {
    private FallbackDistributionOverrideStores() {}

    public static FallbackDistributionOverrideStore newMemoryFallbackDistributionOverrideStore() {
        return new MemoryFallbackDistributionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDistributionOverrideStore newCachedFallbackDistributionOverrideStore(FallbackDistributionOverrideStore inner, int ttl, Clock clock) {
        return new CachedFallbackDistributionOverrideStore(
                inner,
                Caches.<FallbackDistributionOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDistributionOverride> findFallbackDistributionOverrides(FallbackDistributionOverrideStore store, FallbackDistributionOverrideQuery query) {
        return query.apply(store.list());
    }
}
