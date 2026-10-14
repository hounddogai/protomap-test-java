package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastEntryStores {
    private ForecastEntryStores() {}

    public static ForecastEntryStore newMemoryForecastEntryStore() {
        return new MemoryForecastEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastEntryStore newCachedForecastEntryStore(ForecastEntryStore inner, int ttl, Clock clock) {
        return new CachedForecastEntryStore(inner, Caches.<ForecastEntry>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastEntry> findForecastEntries(ForecastEntryStore store, ForecastEntryQuery query) {
        return query.apply(store.list());
    }
}
