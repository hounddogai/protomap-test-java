package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceMetricStores {
    private VarianceMetricStores() {}

    public static VarianceMetricStore newMemoryVarianceMetricStore() {
        return new MemoryVarianceMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceMetricStore newCachedVarianceMetricStore(VarianceMetricStore inner, int ttl, Clock clock) {
        return new CachedVarianceMetricStore(inner, Caches.<VarianceMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<VarianceMetric> findVarianceMetrics(VarianceMetricStore store, VarianceMetricQuery query) {
        return query.apply(store.list());
    }
}
