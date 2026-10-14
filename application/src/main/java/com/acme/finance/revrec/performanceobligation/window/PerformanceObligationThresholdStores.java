package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationThresholdStores {
    private PerformanceObligationThresholdStores() {}

    public static PerformanceObligationThresholdStore newMemoryPerformanceObligationThresholdStore() {
        return new MemoryPerformanceObligationThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationThresholdStore newCachedPerformanceObligationThresholdStore(PerformanceObligationThresholdStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationThresholdStore(
                inner,
                Caches.<PerformanceObligationThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationThreshold> findPerformanceObligationThresholds(PerformanceObligationThresholdStore store, PerformanceObligationThresholdQuery query) {
        return query.apply(store.list());
    }
}
