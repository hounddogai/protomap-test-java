package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnForecastStores {
    private StatutoryReturnForecastStores() {}

    public static StatutoryReturnForecastStore newMemoryStatutoryReturnForecastStore() {
        return new MemoryStatutoryReturnForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnForecastStore newCachedStatutoryReturnForecastStore(StatutoryReturnForecastStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnForecastStore(
                inner,
                Caches.<StatutoryReturnForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnForecast> findStatutoryReturnForecasts(StatutoryReturnForecastStore store, StatutoryReturnForecastQuery query) {
        return query.apply(store.list());
    }
}
