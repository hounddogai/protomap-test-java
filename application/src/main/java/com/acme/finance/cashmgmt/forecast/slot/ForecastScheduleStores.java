package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastScheduleStores {
    private ForecastScheduleStores() {}

    public static ForecastScheduleStore newMemoryForecastScheduleStore() {
        return new MemoryForecastScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastScheduleStore newCachedForecastScheduleStore(ForecastScheduleStore inner, int ttl, Clock clock) {
        return new CachedForecastScheduleStore(inner, Caches.<ForecastSchedule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastSchedule> findForecastSchedules(ForecastScheduleStore store, ForecastScheduleQuery query) {
        return query.apply(store.list());
    }
}
