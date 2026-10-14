package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalScheduleMetricStores {
    private SeasonalScheduleMetricStores() {}

    public static SeasonalScheduleMetricStore newMemorySeasonalScheduleMetricStore() {
        return new MemorySeasonalScheduleMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalScheduleMetricStore newCachedSeasonalScheduleMetricStore(SeasonalScheduleMetricStore inner, int ttl, Clock clock) {
        return new CachedSeasonalScheduleMetricStore(
                inner,
                Caches.<SeasonalScheduleMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalScheduleMetric> findSeasonalScheduleMetrics(SeasonalScheduleMetricStore store, SeasonalScheduleMetricQuery query) {
        return query.apply(store.list());
    }
}
