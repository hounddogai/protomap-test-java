package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCapitalCallForecastStores {
    private LegacyCapitalCallForecastStores() {}

    public static LegacyCapitalCallForecastStore newMemoryLegacyCapitalCallForecastStore() {
        return new MemoryLegacyCapitalCallForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCapitalCallForecastStore newCachedLegacyCapitalCallForecastStore(LegacyCapitalCallForecastStore inner, int ttl, Clock clock) {
        return new CachedLegacyCapitalCallForecastStore(
                inner,
                Caches.<LegacyCapitalCallForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCapitalCallForecast> findLegacyCapitalCallForecasts(LegacyCapitalCallForecastStore store, LegacyCapitalCallForecastQuery query) {
        return query.apply(store.list());
    }
}
