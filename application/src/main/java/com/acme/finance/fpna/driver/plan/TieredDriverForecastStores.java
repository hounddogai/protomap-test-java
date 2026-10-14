package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredDriverForecastStores {
    private TieredDriverForecastStores() {}

    public static TieredDriverForecastStore newMemoryTieredDriverForecastStore() {
        return new MemoryTieredDriverForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredDriverForecastStore newCachedTieredDriverForecastStore(TieredDriverForecastStore inner, int ttl, Clock clock) {
        return new CachedTieredDriverForecastStore(
                inner,
                Caches.<TieredDriverForecast>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredDriverForecast> findTieredDriverForecasts(TieredDriverForecastStore store, TieredDriverForecastQuery query) {
        return query.apply(store.list());
    }
}
