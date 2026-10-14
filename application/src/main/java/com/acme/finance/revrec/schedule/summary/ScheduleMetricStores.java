package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleMetricStores {
    private ScheduleMetricStores() {}

    public static ScheduleMetricStore newMemoryScheduleMetricStore() {
        return new MemoryScheduleMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleMetricStore newCachedScheduleMetricStore(ScheduleMetricStore inner, int ttl, Clock clock) {
        return new CachedScheduleMetricStore(inner, Caches.<ScheduleMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScheduleMetric> findScheduleMetrics(ScheduleMetricStore store, ScheduleMetricQuery query) {
        return query.apply(store.list());
    }
}
