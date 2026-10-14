package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanMetricStores {
    private HeadcountPlanMetricStores() {}

    public static HeadcountPlanMetricStore newMemoryHeadcountPlanMetricStore() {
        return new MemoryHeadcountPlanMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanMetricStore newCachedHeadcountPlanMetricStore(HeadcountPlanMetricStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanMetricStore(inner, Caches.<HeadcountPlanMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanMetric> findHeadcountPlanMetrics(HeadcountPlanMetricStore store, HeadcountPlanMetricQuery query) {
        return query.apply(store.list());
    }
}
