package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultForecastTierStores {
    private DefaultForecastTierStores() {}

    public static DefaultForecastTierStore newMemoryDefaultForecastTierStore() {
        return new MemoryDefaultForecastTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultForecastTierStore newCachedDefaultForecastTierStore(DefaultForecastTierStore inner, int ttl, Clock clock) {
        return new CachedDefaultForecastTierStore(
                inner,
                Caches.<DefaultForecastTier>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultForecastTier> findDefaultForecastTiers(DefaultForecastTierStore store, DefaultForecastTierQuery query) {
        return query.apply(store.list());
    }
}
