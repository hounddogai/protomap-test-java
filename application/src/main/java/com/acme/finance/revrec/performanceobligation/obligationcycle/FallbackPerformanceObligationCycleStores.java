package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPerformanceObligationCycleStores {
    private FallbackPerformanceObligationCycleStores() {}

    public static FallbackPerformanceObligationCycleStore newMemoryFallbackPerformanceObligationCycleStore() {
        return new MemoryFallbackPerformanceObligationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPerformanceObligationCycleStore newCachedFallbackPerformanceObligationCycleStore(FallbackPerformanceObligationCycleStore inner, int ttl, Clock clock) {
        return new CachedFallbackPerformanceObligationCycleStore(
                inner,
                Caches.<FallbackPerformanceObligationCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPerformanceObligationCycle> findFallbackPerformanceObligationCycles(FallbackPerformanceObligationCycleStore store, FallbackPerformanceObligationCycleQuery query) {
        return query.apply(store.list());
    }
}
