package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseForecastStores {
    private RightOfUseForecastStores() {}

    public static RightOfUseForecastStore newMemoryRightOfUseForecastStore() {
        return new MemoryRightOfUseForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseForecastStore newCachedRightOfUseForecastStore(RightOfUseForecastStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseForecastStore(inner, Caches.<RightOfUseForecast>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RightOfUseForecast> findRightOfUseForecasts(RightOfUseForecastStore store, RightOfUseForecastQuery query) {
        return query.apply(store.list());
    }
}
