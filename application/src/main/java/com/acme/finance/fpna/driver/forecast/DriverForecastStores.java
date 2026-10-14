package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverForecastStores {
    private DriverForecastStores() {}

    public static DriverForecastStore newMemoryDriverForecastStore() {
        return new MemoryDriverForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverForecastStore newCachedDriverForecastStore(DriverForecastStore inner, int ttl, Clock clock) {
        return new CachedDriverForecastStore(inner, Caches.<DriverForecast>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DriverForecast> findDriverForecasts(DriverForecastStore store, DriverForecastQuery query) {
        return query.apply(store.list());
    }
}
