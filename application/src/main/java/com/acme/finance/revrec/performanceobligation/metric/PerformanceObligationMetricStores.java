package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationMetricStores {
    private PerformanceObligationMetricStores() {}

    public static PerformanceObligationMetricStore newMemoryPerformanceObligationMetricStore() {
        return new MemoryPerformanceObligationMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationMetricStore newCachedPerformanceObligationMetricStore(PerformanceObligationMetricStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationMetricStore(
                inner,
                Caches.<PerformanceObligationMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationMetric> findPerformanceObligationMetrics(PerformanceObligationMetricStore store, PerformanceObligationMetricQuery query) {
        return query.apply(store.list());
    }
}
