package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantDraftStores {
    private CovenantDraftStores() {}

    public static CovenantDraftStore newMemoryCovenantDraftStore() {
        return new MemoryCovenantDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantDraftStore newCachedCovenantDraftStore(CovenantDraftStore inner, int ttl, Clock clock) {
        return new CachedCovenantDraftStore(inner, Caches.<CovenantDraft>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CovenantDraft> findCovenantDrafts(CovenantDraftStore store, CovenantDraftQuery query) {
        return query.apply(store.list());
    }
}
