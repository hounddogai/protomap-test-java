package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPerformanceObligationExceptionStores {
    private TieredPerformanceObligationExceptionStores() {}

    public static TieredPerformanceObligationExceptionStore newMemoryTieredPerformanceObligationExceptionStore() {
        return new MemoryTieredPerformanceObligationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPerformanceObligationExceptionStore newCachedTieredPerformanceObligationExceptionStore(TieredPerformanceObligationExceptionStore inner, int ttl, Clock clock) {
        return new CachedTieredPerformanceObligationExceptionStore(
                inner,
                Caches.<TieredPerformanceObligationException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<TieredPerformanceObligationException> findTieredPerformanceObligationExceptions(TieredPerformanceObligationExceptionStore store, TieredPerformanceObligationExceptionQuery query) {
        return query.apply(store.list());
    }
}
