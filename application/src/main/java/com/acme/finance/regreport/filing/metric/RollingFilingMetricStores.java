package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingFilingMetricStores {
    private RollingFilingMetricStores() {}

    public static RollingFilingMetricStore newMemoryRollingFilingMetricStore() {
        return new MemoryRollingFilingMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingFilingMetricStore newCachedRollingFilingMetricStore(RollingFilingMetricStore inner, int ttl, Clock clock) {
        return new CachedRollingFilingMetricStore(
                inner,
                Caches.<RollingFilingMetric>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingFilingMetric> findRollingFilingMetrics(RollingFilingMetricStore store, RollingFilingMetricQuery query) {
        return query.apply(store.list());
    }
}
