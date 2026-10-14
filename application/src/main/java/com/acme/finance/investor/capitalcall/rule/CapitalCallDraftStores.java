package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallDraftStores {
    private CapitalCallDraftStores() {}

    public static CapitalCallDraftStore newMemoryCapitalCallDraftStore() {
        return new MemoryCapitalCallDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallDraftStore newCachedCapitalCallDraftStore(CapitalCallDraftStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallDraftStore(inner, Caches.<CapitalCallDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CapitalCallDraft> findCapitalCallDrafts(CapitalCallDraftStore store, CapitalCallDraftQuery query) {
        return query.apply(store.list());
    }
}
