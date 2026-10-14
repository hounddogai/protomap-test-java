package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastBundleStores {
    private ForecastBundleStores() {}

    public static ForecastBundleStore newMemoryForecastBundleStore() {
        return new MemoryForecastBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastBundleStore newCachedForecastBundleStore(ForecastBundleStore inner, int ttl, Clock clock) {
        return new CachedForecastBundleStore(inner, Caches.<ForecastBundle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ForecastBundle> findForecastBundles(ForecastBundleStore store, ForecastBundleQuery query) {
        return query.apply(store.list());
    }
}
