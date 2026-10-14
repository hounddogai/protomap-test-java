package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavBaselineStores {
    private NavBaselineStores() {}

    public static NavBaselineStore newMemoryNavBaselineStore() {
        return new MemoryNavBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavBaselineStore newCachedNavBaselineStore(NavBaselineStore inner, int ttl, Clock clock) {
        return new CachedNavBaselineStore(inner, Caches.<NavBaseline>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NavBaseline> findNavBaselines(NavBaselineStore store, NavBaselineQuery query) {
        return query.apply(store.list());
    }
}
