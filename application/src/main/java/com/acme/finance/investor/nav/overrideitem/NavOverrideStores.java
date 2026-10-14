package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavOverrideStores {
    private NavOverrideStores() {}

    public static NavOverrideStore newMemoryNavOverrideStore() {
        return new MemoryNavOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavOverrideStore newCachedNavOverrideStore(NavOverrideStore inner, int ttl, Clock clock) {
        return new CachedNavOverrideStore(inner, Caches.<NavOverride>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<NavOverride> findNavOverrides(NavOverrideStore store, NavOverrideQuery query) {
        return query.apply(store.list());
    }
}
