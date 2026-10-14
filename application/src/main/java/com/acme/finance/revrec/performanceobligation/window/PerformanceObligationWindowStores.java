package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationWindowStores {
    private PerformanceObligationWindowStores() {}

    public static PerformanceObligationWindowStore newMemoryPerformanceObligationWindowStore() {
        return new MemoryPerformanceObligationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationWindowStore newCachedPerformanceObligationWindowStore(PerformanceObligationWindowStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationWindowStore(
                inner,
                Caches.<PerformanceObligationWindow>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationWindow> findPerformanceObligationWindows(PerformanceObligationWindowStore store, PerformanceObligationWindowQuery query) {
        return query.apply(store.list());
    }
}
