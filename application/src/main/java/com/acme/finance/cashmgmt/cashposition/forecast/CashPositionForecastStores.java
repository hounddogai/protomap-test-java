package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionForecastStores {
    private CashPositionForecastStores() {}

    public static CashPositionForecastStore newMemoryCashPositionForecastStore() {
        return new MemoryCashPositionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionForecastStore newCachedCashPositionForecastStore(CashPositionForecastStore inner, int ttl, Clock clock) {
        return new CachedCashPositionForecastStore(
                inner,
                Caches.<CashPositionForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionForecast> findCashPositionForecasts(CashPositionForecastStore store, CashPositionForecastQuery query) {
        return query.apply(store.list());
    }
}
