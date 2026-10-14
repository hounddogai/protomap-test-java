package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationDraftStores {
    private ReconciliationDraftStores() {}

    public static ReconciliationDraftStore newMemoryReconciliationDraftStore() {
        return new MemoryReconciliationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationDraftStore newCachedReconciliationDraftStore(ReconciliationDraftStore inner, int ttl, Clock clock) {
        return new CachedReconciliationDraftStore(
                inner,
                Caches.<ReconciliationDraft>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationDraft> findReconciliationDrafts(ReconciliationDraftStore store, ReconciliationDraftQuery query) {
        return query.apply(store.list());
    }
}
