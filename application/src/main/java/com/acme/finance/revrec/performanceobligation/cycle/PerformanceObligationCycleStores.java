package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationCycleStores {
    private PerformanceObligationCycleStores() {}

    public static PerformanceObligationCycleStore newMemoryPerformanceObligationCycleStore() {
        return new MemoryPerformanceObligationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationCycleStore newCachedPerformanceObligationCycleStore(PerformanceObligationCycleStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationCycleStore(
                inner,
                Caches.<PerformanceObligationCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationCycle> findPerformanceObligationCycles(PerformanceObligationCycleStore store, PerformanceObligationCycleQuery query) {
        return query.apply(store.list());
    }
}
