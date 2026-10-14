package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingFilingDraftStores {
    private PendingFilingDraftStores() {}

    public static PendingFilingDraftStore newMemoryPendingFilingDraftStore() {
        return new MemoryPendingFilingDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingFilingDraftStore newCachedPendingFilingDraftStore(PendingFilingDraftStore inner, int ttl, Clock clock) {
        return new CachedPendingFilingDraftStore(inner, Caches.<PendingFilingDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PendingFilingDraft> findPendingFilingDrafts(PendingFilingDraftStore store, PendingFilingDraftQuery query) {
        return query.apply(store.list());
    }
}
