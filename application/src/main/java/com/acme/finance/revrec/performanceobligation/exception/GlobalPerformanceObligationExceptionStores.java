package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPerformanceObligationExceptionStores {
    private GlobalPerformanceObligationExceptionStores() {}

    public static GlobalPerformanceObligationExceptionStore newMemoryGlobalPerformanceObligationExceptionStore() {
        return new MemoryGlobalPerformanceObligationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPerformanceObligationExceptionStore newCachedGlobalPerformanceObligationExceptionStore(GlobalPerformanceObligationExceptionStore inner, int ttl, Clock clock) {
        return new CachedGlobalPerformanceObligationExceptionStore(
                inner,
                Caches.<GlobalPerformanceObligationException>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPerformanceObligationException> findGlobalPerformanceObligationExceptions(GlobalPerformanceObligationExceptionStore store, GlobalPerformanceObligationExceptionQuery query) {
        return query.apply(store.list());
    }
}
