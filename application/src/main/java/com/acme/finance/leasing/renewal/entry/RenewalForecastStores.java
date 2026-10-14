package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalForecastStores {
    private RenewalForecastStores() {}

    public static RenewalForecastStore newMemoryRenewalForecastStore() {
        return new MemoryRenewalForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalForecastStore newCachedRenewalForecastStore(RenewalForecastStore inner, int ttl, Clock clock) {
        return new CachedRenewalForecastStore(inner, Caches.<RenewalForecast>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RenewalForecast> findRenewalForecasts(RenewalForecastStore store, RenewalForecastQuery query) {
        return query.apply(store.list());
    }
}
