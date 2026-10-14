package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationPolicyStores {
    private PerformanceObligationPolicyStores() {}

    public static PerformanceObligationPolicyStore newMemoryPerformanceObligationPolicyStore() {
        return new MemoryPerformanceObligationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationPolicyStore newCachedPerformanceObligationPolicyStore(PerformanceObligationPolicyStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationPolicyStore(
                inner,
                Caches.<PerformanceObligationPolicy>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationPolicy> findPerformanceObligationPolicies(PerformanceObligationPolicyStore store, PerformanceObligationPolicyQuery query) {
        return query.apply(store.list());
    }
}
