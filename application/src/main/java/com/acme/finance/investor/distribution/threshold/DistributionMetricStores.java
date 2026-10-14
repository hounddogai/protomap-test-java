package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionMetricStores {
    private DistributionMetricStores() {}

    public static DistributionMetricStore newMemoryDistributionMetricStore() {
        return new MemoryDistributionMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionMetricStore newCachedDistributionMetricStore(DistributionMetricStore inner, int ttl, Clock clock) {
        return new CachedDistributionMetricStore(inner, Caches.<DistributionMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DistributionMetric> findDistributionMetrics(DistributionMetricStore store, DistributionMetricQuery query) {
        return query.apply(store.list());
    }
}
