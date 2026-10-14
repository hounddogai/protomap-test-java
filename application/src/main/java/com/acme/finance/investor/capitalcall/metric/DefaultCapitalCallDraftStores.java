package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCapitalCallDraftStores {
    private DefaultCapitalCallDraftStores() {}

    public static DefaultCapitalCallDraftStore newMemoryDefaultCapitalCallDraftStore() {
        return new MemoryDefaultCapitalCallDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCapitalCallDraftStore newCachedDefaultCapitalCallDraftStore(DefaultCapitalCallDraftStore inner, int ttl, Clock clock) {
        return new CachedDefaultCapitalCallDraftStore(
                inner,
                Caches.<DefaultCapitalCallDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCapitalCallDraft> findDefaultCapitalCallDrafts(DefaultCapitalCallDraftStore store, DefaultCapitalCallDraftQuery query) {
        return query.apply(store.list());
    }
}
