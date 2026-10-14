package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCapitalCallDraftStores {
    private PendingCapitalCallDraftStores() {}

    public static PendingCapitalCallDraftStore newMemoryPendingCapitalCallDraftStore() {
        return new MemoryPendingCapitalCallDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCapitalCallDraftStore newCachedPendingCapitalCallDraftStore(PendingCapitalCallDraftStore inner, int ttl, Clock clock) {
        return new CachedPendingCapitalCallDraftStore(
                inner,
                Caches.<PendingCapitalCallDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingCapitalCallDraft> findPendingCapitalCallDrafts(PendingCapitalCallDraftStore store, PendingCapitalCallDraftQuery query) {
        return query.apply(store.list());
    }
}
