package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionForecastStores {
    private DistributionForecastStores() {}

    public static DistributionForecastStore newMemoryDistributionForecastStore() {
        return new MemoryDistributionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionForecastStore newCachedDistributionForecastStore(DistributionForecastStore inner, int ttl, Clock clock) {
        return new CachedDistributionForecastStore(
                inner,
                Caches.<DistributionForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DistributionForecast> findDistributionForecasts(DistributionForecastStore store, DistributionForecastQuery query) {
        return query.apply(store.list());
    }
}
