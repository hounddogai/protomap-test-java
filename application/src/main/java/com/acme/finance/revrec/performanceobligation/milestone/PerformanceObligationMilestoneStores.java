package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationMilestoneStores {
    private PerformanceObligationMilestoneStores() {}

    public static PerformanceObligationMilestoneStore newMemoryPerformanceObligationMilestoneStore() {
        return new MemoryPerformanceObligationMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationMilestoneStore newCachedPerformanceObligationMilestoneStore(PerformanceObligationMilestoneStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationMilestoneStore(
                inner,
                Caches.<PerformanceObligationMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationMilestone> findPerformanceObligationMilestones(PerformanceObligationMilestoneStore store, PerformanceObligationMilestoneQuery query) {
        return query.apply(store.list());
    }
}
