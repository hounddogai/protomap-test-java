package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPerformanceObligationGroupStores {
    private FallbackPerformanceObligationGroupStores() {}

    public static FallbackPerformanceObligationGroupStore newMemoryFallbackPerformanceObligationGroupStore() {
        return new MemoryFallbackPerformanceObligationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPerformanceObligationGroupStore newCachedFallbackPerformanceObligationGroupStore(FallbackPerformanceObligationGroupStore inner, int ttl, Clock clock) {
        return new CachedFallbackPerformanceObligationGroupStore(
                inner,
                Caches.<FallbackPerformanceObligationGroup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPerformanceObligationGroup> findFallbackPerformanceObligationGroups(FallbackPerformanceObligationGroupStore store, FallbackPerformanceObligationGroupQuery query) {
        return query.apply(store.list());
    }
}
