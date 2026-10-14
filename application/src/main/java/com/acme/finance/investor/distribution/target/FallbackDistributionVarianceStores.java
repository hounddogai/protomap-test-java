package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDistributionVarianceStores {
    private FallbackDistributionVarianceStores() {}

    public static FallbackDistributionVarianceStore newMemoryFallbackDistributionVarianceStore() {
        return new MemoryFallbackDistributionVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDistributionVarianceStore newCachedFallbackDistributionVarianceStore(FallbackDistributionVarianceStore inner, int ttl, Clock clock) {
        return new CachedFallbackDistributionVarianceStore(
                inner,
                Caches.<FallbackDistributionVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDistributionVariance> findFallbackDistributionVariances(FallbackDistributionVarianceStore store, FallbackDistributionVarianceQuery query) {
        return query.apply(store.list());
    }
}
