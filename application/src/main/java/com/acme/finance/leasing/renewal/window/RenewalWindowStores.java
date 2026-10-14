package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalWindowStores {
    private RenewalWindowStores() {}

    public static RenewalWindowStore newMemoryRenewalWindowStore() {
        return new MemoryRenewalWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalWindowStore newCachedRenewalWindowStore(RenewalWindowStore inner, int ttl, Clock clock) {
        return new CachedRenewalWindowStore(inner, Caches.<RenewalWindow>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RenewalWindow> findRenewalWindows(RenewalWindowStore store, RenewalWindowQuery query) {
        return query.apply(store.list());
    }
}
