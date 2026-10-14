package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseForecastStores {
    private PeriodCloseForecastStores() {}

    public static PeriodCloseForecastStore newMemoryPeriodCloseForecastStore() {
        return new MemoryPeriodCloseForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseForecastStore newCachedPeriodCloseForecastStore(PeriodCloseForecastStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseForecastStore(
                inner,
                Caches.<PeriodCloseForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PeriodCloseForecast> findPeriodCloseForecasts(PeriodCloseForecastStore store, PeriodCloseForecastQuery query) {
        return query.apply(store.list());
    }
}
