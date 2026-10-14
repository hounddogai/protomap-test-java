package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationClaimStores {
    private PerformanceObligationClaimStores() {}

    public static PerformanceObligationClaimStore newMemoryPerformanceObligationClaimStore() {
        return new MemoryPerformanceObligationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationClaimStore newCachedPerformanceObligationClaimStore(PerformanceObligationClaimStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationClaimStore(
                inner,
                Caches.<PerformanceObligationClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationClaim> findPerformanceObligationClaims(PerformanceObligationClaimStore store, PerformanceObligationClaimQuery query) {
        return query.apply(store.list());
    }
}
