package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedForecastCycleStores {
    private WeightedForecastCycleStores() {}

    public static WeightedForecastCycleStore newMemoryWeightedForecastCycleStore() {
        return new MemoryWeightedForecastCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedForecastCycleStore newCachedWeightedForecastCycleStore(WeightedForecastCycleStore inner, int ttl, Clock clock) {
        return new CachedWeightedForecastCycleStore(
                inner,
                Caches.<WeightedForecastCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedForecastCycle> findWeightedForecastCycles(WeightedForecastCycleStore store, WeightedForecastCycleQuery query) {
        return query.apply(store.list());
    }
}
