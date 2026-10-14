package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCovenantMetricStores {
    private RegionalCovenantMetricStores() {}

    public static RegionalCovenantMetricStore newMemoryRegionalCovenantMetricStore() {
        return new MemoryRegionalCovenantMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCovenantMetricStore newCachedRegionalCovenantMetricStore(RegionalCovenantMetricStore inner, int ttl, Clock clock) {
        return new CachedRegionalCovenantMetricStore(
                inner,
                Caches.<RegionalCovenantMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCovenantMetric> findRegionalCovenantMetrics(RegionalCovenantMetricStore store, RegionalCovenantMetricQuery query) {
        return query.apply(store.list());
    }
}
