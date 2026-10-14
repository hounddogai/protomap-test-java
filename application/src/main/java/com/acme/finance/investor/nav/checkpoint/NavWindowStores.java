package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavWindowStores {
    private NavWindowStores() {}

    public static NavWindowStore newMemoryNavWindowStore() {
        return new MemoryNavWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavWindowStore newCachedNavWindowStore(NavWindowStore inner, int ttl, Clock clock) {
        return new CachedNavWindowStore(inner, Caches.<NavWindow>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NavWindow> findNavWindows(NavWindowStore store, NavWindowQuery query) {
        return query.apply(store.list());
    }
}
