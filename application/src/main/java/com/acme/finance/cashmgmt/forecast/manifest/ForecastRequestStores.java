package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastRequestStores {
    private ForecastRequestStores() {}

    public static ForecastRequestStore newMemoryForecastRequestStore() {
        return new MemoryForecastRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastRequestStore newCachedForecastRequestStore(ForecastRequestStore inner, int ttl, Clock clock) {
        return new CachedForecastRequestStore(inner, Caches.<ForecastRequest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastRequest> findForecastRequests(ForecastRequestStore store, ForecastRequestQuery query) {
        return query.apply(store.list());
    }
}
