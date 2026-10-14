package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationPlanStores {
    private PerformanceObligationPlanStores() {}

    public static PerformanceObligationPlanStore newMemoryPerformanceObligationPlanStore() {
        return new MemoryPerformanceObligationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationPlanStore newCachedPerformanceObligationPlanStore(PerformanceObligationPlanStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationPlanStore(
                inner,
                Caches.<PerformanceObligationPlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationPlan> findPerformanceObligationPlans(PerformanceObligationPlanStore store, PerformanceObligationPlanQuery query) {
        return query.apply(store.list());
    }
}
