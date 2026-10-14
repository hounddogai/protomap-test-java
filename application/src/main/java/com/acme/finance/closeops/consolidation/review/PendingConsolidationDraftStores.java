package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingConsolidationDraftStores {
    private PendingConsolidationDraftStores() {}

    public static PendingConsolidationDraftStore newMemoryPendingConsolidationDraftStore() {
        return new MemoryPendingConsolidationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingConsolidationDraftStore newCachedPendingConsolidationDraftStore(PendingConsolidationDraftStore inner, int ttl, Clock clock) {
        return new CachedPendingConsolidationDraftStore(
                inner,
                Caches.<PendingConsolidationDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingConsolidationDraft> findPendingConsolidationDrafts(PendingConsolidationDraftStore store, PendingConsolidationDraftQuery query) {
        return query.apply(store.list());
    }
}
