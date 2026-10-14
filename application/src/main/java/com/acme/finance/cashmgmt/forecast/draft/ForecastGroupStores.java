package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastGroupStores {
    private ForecastGroupStores() {}

    public static ForecastGroupStore newMemoryForecastGroupStore() {
        return new MemoryForecastGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastGroupStore newCachedForecastGroupStore(ForecastGroupStore inner, int ttl, Clock clock) {
        return new CachedForecastGroupStore(inner, Caches.<ForecastGroup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastGroup> findForecastGroups(ForecastGroupStore store, ForecastGroupQuery query) {
        return query.apply(store.list());
    }
}
