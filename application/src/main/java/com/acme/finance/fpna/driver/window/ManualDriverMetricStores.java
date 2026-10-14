package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualDriverMetricStores {
    private ManualDriverMetricStores() {}

    public static ManualDriverMetricStore newMemoryManualDriverMetricStore() {
        return new MemoryManualDriverMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualDriverMetricStore newCachedManualDriverMetricStore(ManualDriverMetricStore inner, int ttl, Clock clock) {
        return new CachedManualDriverMetricStore(inner, Caches.<ManualDriverMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ManualDriverMetric> findManualDriverMetrics(ManualDriverMetricStore store, ManualDriverMetricQuery query) {
        return query.apply(store.list());
    }
}
