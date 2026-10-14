package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingPerformanceObligationThresholdStores {
    private RollingPerformanceObligationThresholdStores() {}

    public static RollingPerformanceObligationThresholdStore newMemoryRollingPerformanceObligationThresholdStore() {
        return new MemoryRollingPerformanceObligationThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingPerformanceObligationThresholdStore newCachedRollingPerformanceObligationThresholdStore(RollingPerformanceObligationThresholdStore inner, int ttl, Clock clock) {
        return new CachedRollingPerformanceObligationThresholdStore(
                inner,
                Caches.<RollingPerformanceObligationThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingPerformanceObligationThreshold> findRollingPerformanceObligationThresholds(RollingPerformanceObligationThresholdStore store, RollingPerformanceObligationThresholdQuery query) {
        return query.apply(store.list());
    }
}
