package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredRemeasurementMetricStores {
    private TieredRemeasurementMetricStores() {}

    public static TieredRemeasurementMetricStore newMemoryTieredRemeasurementMetricStore() {
        return new MemoryTieredRemeasurementMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredRemeasurementMetricStore newCachedTieredRemeasurementMetricStore(TieredRemeasurementMetricStore inner, int ttl, Clock clock) {
        return new CachedTieredRemeasurementMetricStore(
                inner,
                Caches.<TieredRemeasurementMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredRemeasurementMetric> findTieredRemeasurementMetrics(TieredRemeasurementMetricStore store, TieredRemeasurementMetricQuery query) {
        return query.apply(store.list());
    }
}
