package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastExceptionStores {
    private ForecastExceptionStores() {}

    public static ForecastExceptionStore newMemoryForecastExceptionStore() {
        return new MemoryForecastExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastExceptionStore newCachedForecastExceptionStore(ForecastExceptionStore inner, int ttl, Clock clock) {
        return new CachedForecastExceptionStore(inner, Caches.<ForecastException>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastException> findForecastExceptions(ForecastExceptionStore store, ForecastExceptionQuery query) {
        return query.apply(store.list());
    }
}
