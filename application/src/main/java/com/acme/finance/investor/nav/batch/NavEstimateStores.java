package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavEstimateStores {
    private NavEstimateStores() {}

    public static NavEstimateStore newMemoryNavEstimateStore() {
        return new MemoryNavEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavEstimateStore newCachedNavEstimateStore(NavEstimateStore inner, int ttl, Clock clock) {
        return new CachedNavEstimateStore(inner, Caches.<NavEstimate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<NavEstimate> findNavEstimates(NavEstimateStore store, NavEstimateQuery query) {
        return query.apply(store.list());
    }
}
