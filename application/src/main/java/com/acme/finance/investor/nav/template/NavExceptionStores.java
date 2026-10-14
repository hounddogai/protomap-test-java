package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavExceptionStores {
    private NavExceptionStores() {}

    public static NavExceptionStore newMemoryNavExceptionStore() {
        return new MemoryNavExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavExceptionStore newCachedNavExceptionStore(NavExceptionStore inner, int ttl, Clock clock) {
        return new CachedNavExceptionStore(inner, Caches.<NavException>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NavException> findNavExceptions(NavExceptionStore store, NavExceptionQuery query) {
        return query.apply(store.list());
    }
}
