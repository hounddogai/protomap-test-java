package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledForecastGroupStores {
    private ScheduledForecastGroupStores() {}

    public static ScheduledForecastGroupStore newMemoryScheduledForecastGroupStore() {
        return new MemoryScheduledForecastGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledForecastGroupStore newCachedScheduledForecastGroupStore(ScheduledForecastGroupStore inner, int ttl, Clock clock) {
        return new CachedScheduledForecastGroupStore(
                inner,
                Caches.<ScheduledForecastGroup>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledForecastGroup> findScheduledForecastGroups(ScheduledForecastGroupStore store, ScheduledForecastGroupQuery query) {
        return query.apply(store.list());
    }
}
