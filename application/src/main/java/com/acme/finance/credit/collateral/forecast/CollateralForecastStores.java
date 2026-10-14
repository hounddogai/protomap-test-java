package com.acme.finance.credit.collateral.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralForecastStores {
    private CollateralForecastStores() {}

    public static CollateralForecastStore newMemoryCollateralForecastStore() {
        return new MemoryCollateralForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralForecastStore newCachedCollateralForecastStore(CollateralForecastStore inner, int ttl, Clock clock) {
        return new CachedCollateralForecastStore(inner, Caches.<CollateralForecast>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CollateralForecast> findCollateralForecasts(CollateralForecastStore store, CollateralForecastQuery query) {
        return query.apply(store.list());
    }
}
