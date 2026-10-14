package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallWindowStores {
    private CapitalCallWindowStores() {}

    public static CapitalCallWindowStore newMemoryCapitalCallWindowStore() {
        return new MemoryCapitalCallWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallWindowStore newCachedCapitalCallWindowStore(CapitalCallWindowStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallWindowStore(inner, Caches.<CapitalCallWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CapitalCallWindow> findCapitalCallWindows(CapitalCallWindowStore store, CapitalCallWindowQuery query) {
        return query.apply(store.list());
    }
}
