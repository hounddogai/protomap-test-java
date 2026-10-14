package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPerformanceObligationPlanStores {
    private StrictPerformanceObligationPlanStores() {}

    public static StrictPerformanceObligationPlanStore newMemoryStrictPerformanceObligationPlanStore() {
        return new MemoryStrictPerformanceObligationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPerformanceObligationPlanStore newCachedStrictPerformanceObligationPlanStore(StrictPerformanceObligationPlanStore inner, int ttl, Clock clock) {
        return new CachedStrictPerformanceObligationPlanStore(
                inner,
                Caches.<StrictPerformanceObligationPlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictPerformanceObligationPlan> findStrictPerformanceObligationPlans(StrictPerformanceObligationPlanStore store, StrictPerformanceObligationPlanQuery query) {
        return query.apply(store.list());
    }
}
