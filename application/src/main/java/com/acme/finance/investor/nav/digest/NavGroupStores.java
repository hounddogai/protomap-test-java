package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavGroupStores {
    private NavGroupStores() {}

    public static NavGroupStore newMemoryNavGroupStore() {
        return new MemoryNavGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavGroupStore newCachedNavGroupStore(NavGroupStore inner, int ttl, Clock clock) {
        return new CachedNavGroupStore(inner, Caches.<NavGroup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NavGroup> findNavGroups(NavGroupStore store, NavGroupQuery query) {
        return query.apply(store.list());
    }
}
