package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingCashPositionForecastStores {
    private RollingCashPositionForecastStores() {}

    public static RollingCashPositionForecastStore newMemoryRollingCashPositionForecastStore() {
        return new MemoryRollingCashPositionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingCashPositionForecastStore newCachedRollingCashPositionForecastStore(RollingCashPositionForecastStore inner, int ttl, Clock clock) {
        return new CachedRollingCashPositionForecastStore(
                inner,
                Caches.<RollingCashPositionForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingCashPositionForecast> findRollingCashPositionForecasts(RollingCashPositionForecastStore store, RollingCashPositionForecastQuery query) {
        return query.apply(store.list());
    }
}
