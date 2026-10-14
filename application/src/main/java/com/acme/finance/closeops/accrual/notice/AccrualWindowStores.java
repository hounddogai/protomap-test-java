package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualWindowStores {
    private AccrualWindowStores() {}

    public static AccrualWindowStore newMemoryAccrualWindowStore() {
        return new MemoryAccrualWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualWindowStore newCachedAccrualWindowStore(AccrualWindowStore inner, int ttl, Clock clock) {
        return new CachedAccrualWindowStore(inner, Caches.<AccrualWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualWindow> findAccrualWindows(AccrualWindowStore store, AccrualWindowQuery query) {
        return query.apply(store.list());
    }
}
