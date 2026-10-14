package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingDistributionThresholdStores {
    private RollingDistributionThresholdStores() {}

    public static RollingDistributionThresholdStore newMemoryRollingDistributionThresholdStore() {
        return new MemoryRollingDistributionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingDistributionThresholdStore newCachedRollingDistributionThresholdStore(RollingDistributionThresholdStore inner, int ttl, Clock clock) {
        return new CachedRollingDistributionThresholdStore(
                inner,
                Caches.<RollingDistributionThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingDistributionThreshold> findRollingDistributionThresholds(RollingDistributionThresholdStore store, RollingDistributionThresholdQuery query) {
        return query.apply(store.list());
    }
}
