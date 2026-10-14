package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavEntryStores {
    private NavEntryStores() {}

    public static NavEntryStore newMemoryNavEntryStore() {
        return new MemoryNavEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavEntryStore newCachedNavEntryStore(NavEntryStore inner, int ttl, Clock clock) {
        return new CachedNavEntryStore(inner, Caches.<NavEntry>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NavEntry> findNavEntries(NavEntryStore store, NavEntryQuery query) {
        return query.apply(store.list());
    }
}
