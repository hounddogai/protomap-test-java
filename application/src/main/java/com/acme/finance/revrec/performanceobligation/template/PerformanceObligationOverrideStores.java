package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationOverrideStores {
    private PerformanceObligationOverrideStores() {}

    public static PerformanceObligationOverrideStore newMemoryPerformanceObligationOverrideStore() {
        return new MemoryPerformanceObligationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationOverrideStore newCachedPerformanceObligationOverrideStore(PerformanceObligationOverrideStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationOverrideStore(
                inner,
                Caches.<PerformanceObligationOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationOverride> findPerformanceObligationOverrides(PerformanceObligationOverrideStore store, PerformanceObligationOverrideQuery query) {
        return query.apply(store.list());
    }
}
