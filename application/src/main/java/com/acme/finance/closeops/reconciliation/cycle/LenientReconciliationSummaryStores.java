package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientReconciliationSummaryStores {
    private LenientReconciliationSummaryStores() {}

    public static LenientReconciliationSummaryStore newMemoryLenientReconciliationSummaryStore() {
        return new MemoryLenientReconciliationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientReconciliationSummaryStore newCachedLenientReconciliationSummaryStore(LenientReconciliationSummaryStore inner, int ttl, Clock clock) {
        return new CachedLenientReconciliationSummaryStore(
                inner,
                Caches.<LenientReconciliationSummary>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientReconciliationSummary> findLenientReconciliationSummaries(LenientReconciliationSummaryStore store, LenientReconciliationSummaryQuery query) {
        return query.apply(store.list());
    }
}
