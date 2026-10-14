package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavMappingStores {
    private NavMappingStores() {}

    public static NavMappingStore newMemoryNavMappingStore() {
        return new MemoryNavMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavMappingStore newCachedNavMappingStore(NavMappingStore inner, int ttl, Clock clock) {
        return new CachedNavMappingStore(inner, Caches.<NavMapping>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NavMapping> findNavMappings(NavMappingStore store, NavMappingQuery query) {
        return query.apply(store.list());
    }
}
