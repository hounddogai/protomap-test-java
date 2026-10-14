package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedSweepForecastStores {
    private WeightedSweepForecastStores() {}

    public static WeightedSweepForecastStore newMemoryWeightedSweepForecastStore() {
        return new MemoryWeightedSweepForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedSweepForecastStore newCachedWeightedSweepForecastStore(WeightedSweepForecastStore inner, int ttl, Clock clock) {
        return new CachedWeightedSweepForecastStore(
                inner,
                Caches.<WeightedSweepForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedSweepForecast> findWeightedSweepForecasts(WeightedSweepForecastStore store, WeightedSweepForecastQuery query) {
        return query.apply(store.list());
    }
}
