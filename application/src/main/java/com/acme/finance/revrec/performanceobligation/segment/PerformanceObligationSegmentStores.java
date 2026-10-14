package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationSegmentStores {
    private PerformanceObligationSegmentStores() {}

    public static PerformanceObligationSegmentStore newMemoryPerformanceObligationSegmentStore() {
        return new MemoryPerformanceObligationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationSegmentStore newCachedPerformanceObligationSegmentStore(PerformanceObligationSegmentStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationSegmentStore(
                inner,
                Caches.<PerformanceObligationSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationSegment> findPerformanceObligationSegments(PerformanceObligationSegmentStore store, PerformanceObligationSegmentQuery query) {
        return query.apply(store.list());
    }
}
