package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPerformanceObligationEntryStores {
    private ManualPerformanceObligationEntryStores() {}

    public static ManualPerformanceObligationEntryStore newMemoryManualPerformanceObligationEntryStore() {
        return new MemoryManualPerformanceObligationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPerformanceObligationEntryStore newCachedManualPerformanceObligationEntryStore(ManualPerformanceObligationEntryStore inner, int ttl, Clock clock) {
        return new CachedManualPerformanceObligationEntryStore(
                inner,
                Caches.<ManualPerformanceObligationEntry>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualPerformanceObligationEntry> findManualPerformanceObligationEntries(ManualPerformanceObligationEntryStore store, ManualPerformanceObligationEntryQuery query) {
        return query.apply(store.list());
    }
}
