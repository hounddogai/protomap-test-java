package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPerformanceObligationWindowStores {
    private GlobalPerformanceObligationWindowStores() {}

    public static GlobalPerformanceObligationWindowStore newMemoryGlobalPerformanceObligationWindowStore() {
        return new MemoryGlobalPerformanceObligationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPerformanceObligationWindowStore newCachedGlobalPerformanceObligationWindowStore(GlobalPerformanceObligationWindowStore inner, int ttl, Clock clock) {
        return new CachedGlobalPerformanceObligationWindowStore(
                inner,
                Caches.<GlobalPerformanceObligationWindow>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPerformanceObligationWindow> findGlobalPerformanceObligationWindows(GlobalPerformanceObligationWindowStore store, GlobalPerformanceObligationWindowQuery query) {
        return query.apply(store.list());
    }
}
