package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedRightOfUseMetricStores {
    private WeightedRightOfUseMetricStores() {}

    public static WeightedRightOfUseMetricStore newMemoryWeightedRightOfUseMetricStore() {
        return new MemoryWeightedRightOfUseMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedRightOfUseMetricStore newCachedWeightedRightOfUseMetricStore(WeightedRightOfUseMetricStore inner, int ttl, Clock clock) {
        return new CachedWeightedRightOfUseMetricStore(
                inner,
                Caches.<WeightedRightOfUseMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedRightOfUseMetric> findWeightedRightOfUseMetrics(WeightedRightOfUseMetricStore store, WeightedRightOfUseMetricQuery query) {
        return query.apply(store.list());
    }
}
