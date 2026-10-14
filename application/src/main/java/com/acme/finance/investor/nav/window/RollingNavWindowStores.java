package com.acme.finance.investor.nav.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingNavWindowStores {
    private RollingNavWindowStores() {}

    public static RollingNavWindowStore newMemoryRollingNavWindowStore() {
        return new MemoryRollingNavWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingNavWindowStore newCachedRollingNavWindowStore(RollingNavWindowStore inner, int ttl, Clock clock) {
        return new CachedRollingNavWindowStore(inner, Caches.<RollingNavWindow>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RollingNavWindow> findRollingNavWindows(RollingNavWindowStore store, RollingNavWindowQuery query) {
        return query.apply(store.list());
    }
}
