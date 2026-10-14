package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRemeasurementForecastStores {
    private LenientRemeasurementForecastStores() {}

    public static LenientRemeasurementForecastStore newMemoryLenientRemeasurementForecastStore() {
        return new MemoryLenientRemeasurementForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRemeasurementForecastStore newCachedLenientRemeasurementForecastStore(LenientRemeasurementForecastStore inner, int ttl, Clock clock) {
        return new CachedLenientRemeasurementForecastStore(
                inner,
                Caches.<LenientRemeasurementForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientRemeasurementForecast> findLenientRemeasurementForecasts(LenientRemeasurementForecastStore store, LenientRemeasurementForecastQuery query) {
        return query.apply(store.list());
    }
}
