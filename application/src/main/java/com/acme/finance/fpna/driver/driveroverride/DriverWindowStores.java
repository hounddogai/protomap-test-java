package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverWindowStores {
    private DriverWindowStores() {}

    public static DriverWindowStore newMemoryDriverWindowStore() {
        return new MemoryDriverWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverWindowStore newCachedDriverWindowStore(DriverWindowStore inner, int ttl, Clock clock) {
        return new CachedDriverWindowStore(inner, Caches.<DriverWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DriverWindow> findDriverWindows(DriverWindowStore store, DriverWindowQuery query) {
        return query.apply(store.list());
    }
}
