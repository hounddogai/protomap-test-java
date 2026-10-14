package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryForecastItemStores {
    private PrimaryForecastItemStores() {}

    public static PrimaryForecastItemStore newMemoryPrimaryForecastItemStore() {
        return new MemoryPrimaryForecastItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryForecastItemStore newCachedPrimaryForecastItemStore(PrimaryForecastItemStore inner, int ttl, Clock clock) {
        return new CachedPrimaryForecastItemStore(
                inner,
                Caches.<PrimaryForecastItem>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryForecastItem> findPrimaryForecastItems(PrimaryForecastItemStore store, PrimaryForecastItemQuery query) {
        return query.apply(store.list());
    }
}
