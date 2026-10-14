package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveScheduleForecastStores {
    private AdaptiveScheduleForecastStores() {}

    public static AdaptiveScheduleForecastStore newMemoryAdaptiveScheduleForecastStore() {
        return new MemoryAdaptiveScheduleForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveScheduleForecastStore newCachedAdaptiveScheduleForecastStore(AdaptiveScheduleForecastStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveScheduleForecastStore(
                inner,
                Caches.<AdaptiveScheduleForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveScheduleForecast> findAdaptiveScheduleForecasts(AdaptiveScheduleForecastStore store, AdaptiveScheduleForecastQuery query) {
        return query.apply(store.list());
    }
}
