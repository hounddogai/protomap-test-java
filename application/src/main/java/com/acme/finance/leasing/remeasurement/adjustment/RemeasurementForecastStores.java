package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementForecastStores {
    private RemeasurementForecastStores() {}

    public static RemeasurementForecastStore newMemoryRemeasurementForecastStore() {
        return new MemoryRemeasurementForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementForecastStore newCachedRemeasurementForecastStore(RemeasurementForecastStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementForecastStore(
                inner,
                Caches.<RemeasurementForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementForecast> findRemeasurementForecasts(RemeasurementForecastStore store, RemeasurementForecastQuery query) {
        return query.apply(store.list());
    }
}
