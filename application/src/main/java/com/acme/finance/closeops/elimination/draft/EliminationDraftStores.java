package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationDraftStores {
    private EliminationDraftStores() {}

    public static EliminationDraftStore newMemoryEliminationDraftStore() {
        return new MemoryEliminationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationDraftStore newCachedEliminationDraftStore(EliminationDraftStore inner, int ttl, Clock clock) {
        return new CachedEliminationDraftStore(inner, Caches.<EliminationDraft>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<EliminationDraft> findEliminationDrafts(EliminationDraftStore store, EliminationDraftQuery query) {
        return query.apply(store.list());
    }
}
