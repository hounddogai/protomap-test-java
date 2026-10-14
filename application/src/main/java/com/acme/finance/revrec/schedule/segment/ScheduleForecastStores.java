package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleForecastStores {
    private ScheduleForecastStores() {}

    public static ScheduleForecastStore newMemoryScheduleForecastStore() {
        return new MemoryScheduleForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleForecastStore newCachedScheduleForecastStore(ScheduleForecastStore inner, int ttl, Clock clock) {
        return new CachedScheduleForecastStore(inner, Caches.<ScheduleForecast>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScheduleForecast> findScheduleForecasts(ScheduleForecastStore store, ScheduleForecastQuery query) {
        return query.apply(store.list());
    }
}
