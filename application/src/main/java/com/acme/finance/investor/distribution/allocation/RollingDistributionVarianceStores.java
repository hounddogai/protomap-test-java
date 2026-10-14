package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingDistributionVarianceStores {
    private RollingDistributionVarianceStores() {}

    public static RollingDistributionVarianceStore newMemoryRollingDistributionVarianceStore() {
        return new MemoryRollingDistributionVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingDistributionVarianceStore newCachedRollingDistributionVarianceStore(RollingDistributionVarianceStore inner, int ttl, Clock clock) {
        return new CachedRollingDistributionVarianceStore(
                inner,
                Caches.<RollingDistributionVariance>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingDistributionVariance> findRollingDistributionVariances(RollingDistributionVarianceStore store, RollingDistributionVarianceQuery query) {
        return query.apply(store.list());
    }
}
