package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingSweepForecastStores {
    private RollingSweepForecastStores() {}

    public static RollingSweepForecastStore newMemoryRollingSweepForecastStore() {
        return new MemoryRollingSweepForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingSweepForecastStore newCachedRollingSweepForecastStore(RollingSweepForecastStore inner, int ttl, Clock clock) {
        return new CachedRollingSweepForecastStore(
                inner,
                Caches.<RollingSweepForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingSweepForecast> findRollingSweepForecasts(RollingSweepForecastStore store, RollingSweepForecastQuery query) {
        return query.apply(store.list());
    }
}
