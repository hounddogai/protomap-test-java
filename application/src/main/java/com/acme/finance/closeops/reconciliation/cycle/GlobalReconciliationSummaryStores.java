package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalReconciliationSummaryStores {
    private GlobalReconciliationSummaryStores() {}

    public static GlobalReconciliationSummaryStore newMemoryGlobalReconciliationSummaryStore() {
        return new MemoryGlobalReconciliationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalReconciliationSummaryStore newCachedGlobalReconciliationSummaryStore(GlobalReconciliationSummaryStore inner, int ttl, Clock clock) {
        return new CachedGlobalReconciliationSummaryStore(
                inner,
                Caches.<GlobalReconciliationSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalReconciliationSummary> findGlobalReconciliationSummaries(GlobalReconciliationSummaryStore store, GlobalReconciliationSummaryQuery query) {
        return query.apply(store.list());
    }
}
