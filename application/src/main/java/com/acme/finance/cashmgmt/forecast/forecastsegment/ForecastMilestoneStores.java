package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastMilestoneStores {
    private ForecastMilestoneStores() {}

    public static ForecastMilestoneStore newMemoryForecastMilestoneStore() {
        return new MemoryForecastMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastMilestoneStore newCachedForecastMilestoneStore(ForecastMilestoneStore inner, int ttl, Clock clock) {
        return new CachedForecastMilestoneStore(inner, Caches.<ForecastMilestone>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ForecastMilestone> findForecastMilestones(ForecastMilestoneStore store, ForecastMilestoneQuery query) {
        return query.apply(store.list());
    }
}
