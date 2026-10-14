package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualScheduleMetricStores {
    private ManualScheduleMetricStores() {}

    public static ManualScheduleMetricStore newMemoryManualScheduleMetricStore() {
        return new MemoryManualScheduleMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualScheduleMetricStore newCachedManualScheduleMetricStore(ManualScheduleMetricStore inner, int ttl, Clock clock) {
        return new CachedManualScheduleMetricStore(
                inner,
                Caches.<ManualScheduleMetric>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualScheduleMetric> findManualScheduleMetrics(ManualScheduleMetricStore store, ManualScheduleMetricQuery query) {
        return query.apply(store.list());
    }
}
