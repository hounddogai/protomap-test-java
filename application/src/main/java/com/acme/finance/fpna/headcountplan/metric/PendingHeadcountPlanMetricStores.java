package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingHeadcountPlanMetricStores {
    private PendingHeadcountPlanMetricStores() {}

    public static PendingHeadcountPlanMetricStore newMemoryPendingHeadcountPlanMetricStore() {
        return new MemoryPendingHeadcountPlanMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingHeadcountPlanMetricStore newCachedPendingHeadcountPlanMetricStore(PendingHeadcountPlanMetricStore inner, int ttl, Clock clock) {
        return new CachedPendingHeadcountPlanMetricStore(
                inner,
                Caches.<PendingHeadcountPlanMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingHeadcountPlanMetric> findPendingHeadcountPlanMetrics(PendingHeadcountPlanMetricStore store, PendingHeadcountPlanMetricQuery query) {
        return query.apply(store.list());
    }
}
