package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPerformanceObligationEntryStores {
    private FallbackPerformanceObligationEntryStores() {}

    public static FallbackPerformanceObligationEntryStore newMemoryFallbackPerformanceObligationEntryStore() {
        return new MemoryFallbackPerformanceObligationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPerformanceObligationEntryStore newCachedFallbackPerformanceObligationEntryStore(FallbackPerformanceObligationEntryStore inner, int ttl, Clock clock) {
        return new CachedFallbackPerformanceObligationEntryStore(
                inner,
                Caches.<FallbackPerformanceObligationEntry>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPerformanceObligationEntry> findFallbackPerformanceObligationEntries(FallbackPerformanceObligationEntryStore store, FallbackPerformanceObligationEntryQuery query) {
        return query.apply(store.list());
    }
}
