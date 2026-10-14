package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavDraftStores {
    private NavDraftStores() {}

    public static NavDraftStore newMemoryNavDraftStore() {
        return new MemoryNavDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavDraftStore newCachedNavDraftStore(NavDraftStore inner, int ttl, Clock clock) {
        return new CachedNavDraftStore(inner, Caches.<NavDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NavDraft> findNavDrafts(NavDraftStore store, NavDraftQuery query) {
        return query.apply(store.list());
    }
}
