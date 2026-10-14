package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalDistributionForecastStores {
    private RegionalDistributionForecastStores() {}

    public static RegionalDistributionForecastStore newMemoryRegionalDistributionForecastStore() {
        return new MemoryRegionalDistributionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalDistributionForecastStore newCachedRegionalDistributionForecastStore(RegionalDistributionForecastStore inner, int ttl, Clock clock) {
        return new CachedRegionalDistributionForecastStore(
                inner,
                Caches.<RegionalDistributionForecast>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalDistributionForecast> findRegionalDistributionForecasts(RegionalDistributionForecastStore store, RegionalDistributionForecastQuery query) {
        return query.apply(store.list());
    }
}
