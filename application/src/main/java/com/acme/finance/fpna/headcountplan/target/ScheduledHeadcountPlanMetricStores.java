package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledHeadcountPlanMetricStores {
    private ScheduledHeadcountPlanMetricStores() {}

    public static ScheduledHeadcountPlanMetricStore newMemoryScheduledHeadcountPlanMetricStore() {
        return new MemoryScheduledHeadcountPlanMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledHeadcountPlanMetricStore newCachedScheduledHeadcountPlanMetricStore(ScheduledHeadcountPlanMetricStore inner, int ttl, Clock clock) {
        return new CachedScheduledHeadcountPlanMetricStore(
                inner,
                Caches.<ScheduledHeadcountPlanMetric>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledHeadcountPlanMetric> findScheduledHeadcountPlanMetrics(ScheduledHeadcountPlanMetricStore store, ScheduledHeadcountPlanMetricQuery query) {
        return query.apply(store.list());
    }
}
