package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionVarianceStores {
    private DistributionVarianceStores() {}

    public static DistributionVarianceStore newMemoryDistributionVarianceStore() {
        return new MemoryDistributionVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionVarianceStore newCachedDistributionVarianceStore(DistributionVarianceStore inner, int ttl, Clock clock) {
        return new CachedDistributionVarianceStore(
                inner,
                Caches.<DistributionVariance>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DistributionVariance> findDistributionVariances(DistributionVarianceStore store, DistributionVarianceQuery query) {
        return query.apply(store.list());
    }
}
