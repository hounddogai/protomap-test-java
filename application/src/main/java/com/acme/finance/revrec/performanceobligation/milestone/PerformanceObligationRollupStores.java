package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationRollupStores {
    private PerformanceObligationRollupStores() {}

    public static PerformanceObligationRollupStore newMemoryPerformanceObligationRollupStore() {
        return new MemoryPerformanceObligationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationRollupStore newCachedPerformanceObligationRollupStore(PerformanceObligationRollupStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationRollupStore(
                inner,
                Caches.<PerformanceObligationRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationRollup> findPerformanceObligationRollups(PerformanceObligationRollupStore store, PerformanceObligationRollupQuery query) {
        return query.apply(store.list());
    }
}
