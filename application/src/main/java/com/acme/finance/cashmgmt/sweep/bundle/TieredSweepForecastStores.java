package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredSweepForecastStores {
    private TieredSweepForecastStores() {}

    public static TieredSweepForecastStore newMemoryTieredSweepForecastStore() {
        return new MemoryTieredSweepForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredSweepForecastStore newCachedTieredSweepForecastStore(TieredSweepForecastStore inner, int ttl, Clock clock) {
        return new CachedTieredSweepForecastStore(
                inner,
                Caches.<TieredSweepForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredSweepForecast> findTieredSweepForecasts(TieredSweepForecastStore store, TieredSweepForecastQuery query) {
        return query.apply(store.list());
    }
}
