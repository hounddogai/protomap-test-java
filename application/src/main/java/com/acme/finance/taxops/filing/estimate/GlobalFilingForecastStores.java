package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalFilingForecastStores {
    private GlobalFilingForecastStores() {}

    public static GlobalFilingForecastStore newMemoryGlobalFilingForecastStore() {
        return new MemoryGlobalFilingForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalFilingForecastStore newCachedGlobalFilingForecastStore(GlobalFilingForecastStore inner, int ttl, Clock clock) {
        return new CachedGlobalFilingForecastStore(
                inner,
                Caches.<GlobalFilingForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalFilingForecast> findGlobalFilingForecasts(GlobalFilingForecastStore store, GlobalFilingForecastQuery query) {
        return query.apply(store.list());
    }
}
