package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantMetricStores {
    private CovenantMetricStores() {}

    public static CovenantMetricStore newMemoryCovenantMetricStore() {
        return new MemoryCovenantMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantMetricStore newCachedCovenantMetricStore(CovenantMetricStore inner, int ttl, Clock clock) {
        return new CachedCovenantMetricStore(inner, Caches.<CovenantMetric>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CovenantMetric> findCovenantMetrics(CovenantMetricStore store, CovenantMetricQuery query) {
        return query.apply(store.list());
    }
}
