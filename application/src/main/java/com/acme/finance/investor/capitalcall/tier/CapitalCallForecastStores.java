package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallForecastStores {
    private CapitalCallForecastStores() {}

    public static CapitalCallForecastStore newMemoryCapitalCallForecastStore() {
        return new MemoryCapitalCallForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallForecastStore newCachedCapitalCallForecastStore(CapitalCallForecastStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallForecastStore(
                inner,
                Caches.<CapitalCallForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallForecast> findCapitalCallForecasts(CapitalCallForecastStore store, CapitalCallForecastQuery query) {
        return query.apply(store.list());
    }
}
