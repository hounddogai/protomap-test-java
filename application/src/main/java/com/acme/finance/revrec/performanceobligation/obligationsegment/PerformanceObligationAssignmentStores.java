package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationAssignmentStores {
    private PerformanceObligationAssignmentStores() {}

    public static PerformanceObligationAssignmentStore newMemoryPerformanceObligationAssignmentStore() {
        return new MemoryPerformanceObligationAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationAssignmentStore newCachedPerformanceObligationAssignmentStore(PerformanceObligationAssignmentStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationAssignmentStore(
                inner,
                Caches.<PerformanceObligationAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationAssignment> findPerformanceObligationAssignments(PerformanceObligationAssignmentStore store, PerformanceObligationAssignmentQuery query) {
        return query.apply(store.list());
    }
}
