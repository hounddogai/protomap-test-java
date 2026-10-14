package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureMetricStores {
    private ExposureMetricStores() {}

    public static ExposureMetricStore newMemoryExposureMetricStore() {
        return new MemoryExposureMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureMetricStore newCachedExposureMetricStore(ExposureMetricStore inner, int ttl, Clock clock) {
        return new CachedExposureMetricStore(inner, Caches.<ExposureMetric>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ExposureMetric> findExposureMetrics(ExposureMetricStore store, ExposureMetricQuery query) {
        return query.apply(store.list());
    }
}
