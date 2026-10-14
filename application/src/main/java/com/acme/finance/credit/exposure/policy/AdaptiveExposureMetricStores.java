package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveExposureMetricStores {
    private AdaptiveExposureMetricStores() {}

    public static AdaptiveExposureMetricStore newMemoryAdaptiveExposureMetricStore() {
        return new MemoryAdaptiveExposureMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveExposureMetricStore newCachedAdaptiveExposureMetricStore(AdaptiveExposureMetricStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveExposureMetricStore(
                inner,
                Caches.<AdaptiveExposureMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveExposureMetric> findAdaptiveExposureMetrics(AdaptiveExposureMetricStore store, AdaptiveExposureMetricQuery query) {
        return query.apply(store.list());
    }
}
