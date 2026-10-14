package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastItemStores {
    private ForecastItemStores() {}

    public static ForecastItemStore newMemoryForecastItemStore() {
        return new MemoryForecastItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastItemStore newCachedForecastItemStore(ForecastItemStore inner, int ttl, Clock clock) {
        return new CachedForecastItemStore(inner, Caches.<ForecastItem>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastItem> findForecastItems(ForecastItemStore store, ForecastItemQuery query) {
        return query.apply(store.list());
    }
}
