package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceForecastStores {
    private VarianceForecastStores() {}

    public static VarianceForecastStore newMemoryVarianceForecastStore() {
        return new MemoryVarianceForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceForecastStore newCachedVarianceForecastStore(VarianceForecastStore inner, int ttl, Clock clock) {
        return new CachedVarianceForecastStore(inner, Caches.<VarianceForecast>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VarianceForecast> findVarianceForecasts(VarianceForecastStore store, VarianceForecastQuery query) {
        return query.apply(store.list());
    }
}
