package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptivePerformanceObligationPolicyStores {
    private AdaptivePerformanceObligationPolicyStores() {}

    public static AdaptivePerformanceObligationPolicyStore newMemoryAdaptivePerformanceObligationPolicyStore() {
        return new MemoryAdaptivePerformanceObligationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptivePerformanceObligationPolicyStore newCachedAdaptivePerformanceObligationPolicyStore(AdaptivePerformanceObligationPolicyStore inner, int ttl, Clock clock) {
        return new CachedAdaptivePerformanceObligationPolicyStore(
                inner,
                Caches.<AdaptivePerformanceObligationPolicy>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptivePerformanceObligationPolicy> findAdaptivePerformanceObligationPolicies(AdaptivePerformanceObligationPolicyStore store, AdaptivePerformanceObligationPolicyQuery query) {
        return query.apply(store.list());
    }
}
