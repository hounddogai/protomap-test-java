package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackReconciliationDraftStores {
    private FallbackReconciliationDraftStores() {}

    public static FallbackReconciliationDraftStore newMemoryFallbackReconciliationDraftStore() {
        return new MemoryFallbackReconciliationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackReconciliationDraftStore newCachedFallbackReconciliationDraftStore(FallbackReconciliationDraftStore inner, int ttl, Clock clock) {
        return new CachedFallbackReconciliationDraftStore(
                inner,
                Caches.<FallbackReconciliationDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackReconciliationDraft> findFallbackReconciliationDrafts(FallbackReconciliationDraftStore store, FallbackReconciliationDraftQuery query) {
        return query.apply(store.list());
    }
}
