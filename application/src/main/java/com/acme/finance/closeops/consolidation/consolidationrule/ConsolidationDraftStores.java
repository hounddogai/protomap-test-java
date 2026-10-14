package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationDraftStores {
    private ConsolidationDraftStores() {}

    public static ConsolidationDraftStore newMemoryConsolidationDraftStore() {
        return new MemoryConsolidationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationDraftStore newCachedConsolidationDraftStore(ConsolidationDraftStore inner, int ttl, Clock clock) {
        return new CachedConsolidationDraftStore(inner, Caches.<ConsolidationDraft>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ConsolidationDraft> findConsolidationDrafts(ConsolidationDraftStore store, ConsolidationDraftQuery query) {
        return query.apply(store.list());
    }
}
