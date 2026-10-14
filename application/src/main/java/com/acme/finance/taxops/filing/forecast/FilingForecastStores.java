package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingForecastStores {
    private FilingForecastStores() {}

    public static FilingForecastStore newMemoryFilingForecastStore() {
        return new MemoryFilingForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingForecastStore newCachedFilingForecastStore(FilingForecastStore inner, int ttl, Clock clock) {
        return new CachedFilingForecastStore(inner, Caches.<FilingForecast>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingForecast> findFilingForecasts(FilingForecastStore store, FilingForecastQuery query) {
        return query.apply(store.list());
    }
}
