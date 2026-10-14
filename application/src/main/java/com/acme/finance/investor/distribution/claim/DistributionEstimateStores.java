package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionEstimateStores {
    private DistributionEstimateStores() {}

    public static DistributionEstimateStore newMemoryDistributionEstimateStore() {
        return new MemoryDistributionEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionEstimateStore newCachedDistributionEstimateStore(DistributionEstimateStore inner, int ttl, Clock clock) {
        return new CachedDistributionEstimateStore(
                inner,
                Caches.<DistributionEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DistributionEstimate> findDistributionEstimates(DistributionEstimateStore store, DistributionEstimateQuery query) {
        return query.apply(store.list());
    }
}
