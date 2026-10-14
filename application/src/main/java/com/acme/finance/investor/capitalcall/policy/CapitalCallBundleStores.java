package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallBundleStores {
    private CapitalCallBundleStores() {}

    public static CapitalCallBundleStore newMemoryCapitalCallBundleStore() {
        return new MemoryCapitalCallBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallBundleStore newCachedCapitalCallBundleStore(CapitalCallBundleStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallBundleStore(inner, Caches.<CapitalCallBundle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CapitalCallBundle> findCapitalCallBundles(CapitalCallBundleStore store, CapitalCallBundleQuery query) {
        return query.apply(store.list());
    }
}
