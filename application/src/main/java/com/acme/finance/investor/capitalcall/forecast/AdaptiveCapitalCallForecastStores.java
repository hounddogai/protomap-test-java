package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCapitalCallForecastStores {
    private AdaptiveCapitalCallForecastStores() {}

    public static AdaptiveCapitalCallForecastStore newMemoryAdaptiveCapitalCallForecastStore() {
        return new MemoryAdaptiveCapitalCallForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCapitalCallForecastStore newCachedAdaptiveCapitalCallForecastStore(AdaptiveCapitalCallForecastStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCapitalCallForecastStore(
                inner,
                Caches.<AdaptiveCapitalCallForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCapitalCallForecast> findAdaptiveCapitalCallForecasts(AdaptiveCapitalCallForecastStore store, AdaptiveCapitalCallForecastQuery query) {
        return query.apply(store.list());
    }
}
