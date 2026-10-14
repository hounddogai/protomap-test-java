package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastVarianceStores {
    private ForecastVarianceStores() {}

    public static ForecastVarianceStore newMemoryForecastVarianceStore() {
        return new MemoryForecastVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastVarianceStore newCachedForecastVarianceStore(ForecastVarianceStore inner, int ttl, Clock clock) {
        return new CachedForecastVarianceStore(inner, Caches.<ForecastVariance>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastVariance> findForecastVariances(ForecastVarianceStore store, ForecastVarianceQuery query) {
        return query.apply(store.list());
    }
}
