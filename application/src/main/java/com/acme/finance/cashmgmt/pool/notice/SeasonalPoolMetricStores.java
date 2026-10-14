package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPoolMetricStores {
    private SeasonalPoolMetricStores() {}

    public static SeasonalPoolMetricStore newMemorySeasonalPoolMetricStore() {
        return new MemorySeasonalPoolMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPoolMetricStore newCachedSeasonalPoolMetricStore(SeasonalPoolMetricStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPoolMetricStore(inner, Caches.<SeasonalPoolMetric>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SeasonalPoolMetric> findSeasonalPoolMetrics(SeasonalPoolMetricStore store, SeasonalPoolMetricQuery query) {
        return query.apply(store.list());
    }
}
