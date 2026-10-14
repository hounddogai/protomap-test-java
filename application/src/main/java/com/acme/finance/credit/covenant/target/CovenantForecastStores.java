package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantForecastStores {
    private CovenantForecastStores() {}

    public static CovenantForecastStore newMemoryCovenantForecastStore() {
        return new MemoryCovenantForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantForecastStore newCachedCovenantForecastStore(CovenantForecastStore inner, int ttl, Clock clock) {
        return new CachedCovenantForecastStore(inner, Caches.<CovenantForecast>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CovenantForecast> findCovenantForecasts(CovenantForecastStore store, CovenantForecastQuery query) {
        return query.apply(store.list());
    }
}
