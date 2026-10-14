package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastTierStores {
    private ForecastTierStores() {}

    public static ForecastTierStore newMemoryForecastTierStore() {
        return new MemoryForecastTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastTierStore newCachedForecastTierStore(ForecastTierStore inner, int ttl, Clock clock) {
        return new CachedForecastTierStore(inner, Caches.<ForecastTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ForecastTier> findForecastTiers(ForecastTierStore store, ForecastTierQuery query) {
        return query.apply(store.list());
    }
}
