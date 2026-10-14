package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastMetricStores {
    private ForecastMetricStores() {}

    public static ForecastMetricStore newMemoryForecastMetricStore() {
        return new MemoryForecastMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastMetricStore newCachedForecastMetricStore(ForecastMetricStore inner, int ttl, Clock clock) {
        return new CachedForecastMetricStore(inner, Caches.<ForecastMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ForecastMetric> findForecastMetrics(ForecastMetricStore store, ForecastMetricQuery query) {
        return query.apply(store.list());
    }
}
