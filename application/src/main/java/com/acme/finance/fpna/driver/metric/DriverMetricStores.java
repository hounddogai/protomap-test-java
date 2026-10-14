package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverMetricStores {
    private DriverMetricStores() {}

    public static DriverMetricStore newMemoryDriverMetricStore() {
        return new MemoryDriverMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverMetricStore newCachedDriverMetricStore(DriverMetricStore inner, int ttl, Clock clock) {
        return new CachedDriverMetricStore(inner, Caches.<DriverMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DriverMetric> findDriverMetrics(DriverMetricStore store, DriverMetricQuery query) {
        return query.apply(store.list());
    }
}
