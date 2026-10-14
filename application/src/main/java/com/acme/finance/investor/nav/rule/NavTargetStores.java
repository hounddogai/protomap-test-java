package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavTargetStores {
    private NavTargetStores() {}

    public static NavTargetStore newMemoryNavTargetStore() {
        return new MemoryNavTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavTargetStore newCachedNavTargetStore(NavTargetStore inner, int ttl, Clock clock) {
        return new CachedNavTargetStore(inner, Caches.<NavTarget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NavTarget> findNavTargets(NavTargetStore store, NavTargetQuery query) {
        return query.apply(store.list());
    }
}
