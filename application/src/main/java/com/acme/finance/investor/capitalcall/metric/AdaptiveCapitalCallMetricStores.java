package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCapitalCallMetricStores {
    private AdaptiveCapitalCallMetricStores() {}

    public static AdaptiveCapitalCallMetricStore newMemoryAdaptiveCapitalCallMetricStore() {
        return new MemoryAdaptiveCapitalCallMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCapitalCallMetricStore newCachedAdaptiveCapitalCallMetricStore(AdaptiveCapitalCallMetricStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCapitalCallMetricStore(
                inner,
                Caches.<AdaptiveCapitalCallMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCapitalCallMetric> findAdaptiveCapitalCallMetrics(AdaptiveCapitalCallMetricStore store, AdaptiveCapitalCallMetricQuery query) {
        return query.apply(store.list());
    }
}
