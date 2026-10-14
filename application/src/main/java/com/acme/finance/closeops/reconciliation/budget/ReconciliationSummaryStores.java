package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationSummaryStores {
    private ReconciliationSummaryStores() {}

    public static ReconciliationSummaryStore newMemoryReconciliationSummaryStore() {
        return new MemoryReconciliationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationSummaryStore newCachedReconciliationSummaryStore(ReconciliationSummaryStore inner, int ttl, Clock clock) {
        return new CachedReconciliationSummaryStore(
                inner,
                Caches.<ReconciliationSummary>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationSummary> findReconciliationSummaries(ReconciliationSummaryStore store, ReconciliationSummaryQuery query) {
        return query.apply(store.list());
    }
}
