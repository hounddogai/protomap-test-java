package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPerformanceObligationClaimStores {
    private FallbackPerformanceObligationClaimStores() {}

    public static FallbackPerformanceObligationClaimStore newMemoryFallbackPerformanceObligationClaimStore() {
        return new MemoryFallbackPerformanceObligationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPerformanceObligationClaimStore newCachedFallbackPerformanceObligationClaimStore(FallbackPerformanceObligationClaimStore inner, int ttl, Clock clock) {
        return new CachedFallbackPerformanceObligationClaimStore(
                inner,
                Caches.<FallbackPerformanceObligationClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPerformanceObligationClaim> findFallbackPerformanceObligationClaims(FallbackPerformanceObligationClaimStore store, FallbackPerformanceObligationClaimQuery query) {
        return query.apply(store.list());
    }
}
