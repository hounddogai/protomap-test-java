package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPerformanceObligationSegmentStores {
    private SeasonalPerformanceObligationSegmentStores() {}

    public static SeasonalPerformanceObligationSegmentStore newMemorySeasonalPerformanceObligationSegmentStore() {
        return new MemorySeasonalPerformanceObligationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPerformanceObligationSegmentStore newCachedSeasonalPerformanceObligationSegmentStore(SeasonalPerformanceObligationSegmentStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPerformanceObligationSegmentStore(
                inner,
                Caches.<SeasonalPerformanceObligationSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPerformanceObligationSegment> findSeasonalPerformanceObligationSegments(SeasonalPerformanceObligationSegmentStore store, SeasonalPerformanceObligationSegmentQuery query) {
        return query.apply(store.list());
    }
}
