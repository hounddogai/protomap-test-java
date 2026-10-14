package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverExceptionStores {
    private DriverExceptionStores() {}

    public static DriverExceptionStore newMemoryDriverExceptionStore() {
        return new MemoryDriverExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverExceptionStore newCachedDriverExceptionStore(DriverExceptionStore inner, int ttl, Clock clock) {
        return new CachedDriverExceptionStore(inner, Caches.<DriverException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DriverException> findDriverExceptions(DriverExceptionStore store, DriverExceptionQuery query) {
        return query.apply(store.list());
    }
}
