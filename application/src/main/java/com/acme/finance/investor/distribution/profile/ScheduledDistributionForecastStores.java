package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledDistributionForecastStores {
    private ScheduledDistributionForecastStores() {}

    public static ScheduledDistributionForecastStore newMemoryScheduledDistributionForecastStore() {
        return new MemoryScheduledDistributionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledDistributionForecastStore newCachedScheduledDistributionForecastStore(ScheduledDistributionForecastStore inner, int ttl, Clock clock) {
        return new CachedScheduledDistributionForecastStore(
                inner,
                Caches.<ScheduledDistributionForecast>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledDistributionForecast> findScheduledDistributionForecasts(ScheduledDistributionForecastStore store, ScheduledDistributionForecastQuery query) {
        return query.apply(store.list());
    }
}
