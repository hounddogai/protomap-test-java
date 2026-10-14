package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnDraftStores {
    private StatutoryReturnDraftStores() {}

    public static StatutoryReturnDraftStore newMemoryStatutoryReturnDraftStore() {
        return new MemoryStatutoryReturnDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnDraftStore newCachedStatutoryReturnDraftStore(StatutoryReturnDraftStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnDraftStore(
                inner,
                Caches.<StatutoryReturnDraft>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnDraft> findStatutoryReturnDrafts(StatutoryReturnDraftStore store, StatutoryReturnDraftQuery query) {
        return query.apply(store.list());
    }
}
