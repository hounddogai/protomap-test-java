package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCovenantForecastStores {
    private LegacyCovenantForecastStores() {}

    public static LegacyCovenantForecastStore newMemoryLegacyCovenantForecastStore() {
        return new MemoryLegacyCovenantForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCovenantForecastStore newCachedLegacyCovenantForecastStore(LegacyCovenantForecastStore inner, int ttl, Clock clock) {
        return new CachedLegacyCovenantForecastStore(
                inner,
                Caches.<LegacyCovenantForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCovenantForecast> findLegacyCovenantForecasts(LegacyCovenantForecastStore store, LegacyCovenantForecastQuery query) {
        return query.apply(store.list());
    }
}
