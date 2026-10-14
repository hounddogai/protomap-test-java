package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationBundleStores {
    private PerformanceObligationBundleStores() {}

    public static PerformanceObligationBundleStore newMemoryPerformanceObligationBundleStore() {
        return new MemoryPerformanceObligationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationBundleStore newCachedPerformanceObligationBundleStore(PerformanceObligationBundleStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationBundleStore(
                inner,
                Caches.<PerformanceObligationBundle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationBundle> findPerformanceObligationBundles(PerformanceObligationBundleStore store, PerformanceObligationBundleQuery query) {
        return query.apply(store.list());
    }
}
