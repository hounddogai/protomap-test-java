package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptivePerformanceObligationClaimStores {
    private AdaptivePerformanceObligationClaimStores() {}

    public static AdaptivePerformanceObligationClaimStore newMemoryAdaptivePerformanceObligationClaimStore() {
        return new MemoryAdaptivePerformanceObligationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptivePerformanceObligationClaimStore newCachedAdaptivePerformanceObligationClaimStore(AdaptivePerformanceObligationClaimStore inner, int ttl, Clock clock) {
        return new CachedAdaptivePerformanceObligationClaimStore(
                inner,
                Caches.<AdaptivePerformanceObligationClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptivePerformanceObligationClaim> findAdaptivePerformanceObligationClaims(AdaptivePerformanceObligationClaimStore store, AdaptivePerformanceObligationClaimQuery query) {
        return query.apply(store.list());
    }
}
