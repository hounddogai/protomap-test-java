package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationGroupStores {
    private PerformanceObligationGroupStores() {}

    public static PerformanceObligationGroupStore newMemoryPerformanceObligationGroupStore() {
        return new MemoryPerformanceObligationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationGroupStore newCachedPerformanceObligationGroupStore(PerformanceObligationGroupStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationGroupStore(
                inner,
                Caches.<PerformanceObligationGroup>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationGroup> findPerformanceObligationGroups(PerformanceObligationGroupStore store, PerformanceObligationGroupQuery query) {
        return query.apply(store.list());
    }
}
