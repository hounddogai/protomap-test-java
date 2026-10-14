package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverMappingStores {
    private DriverMappingStores() {}

    public static DriverMappingStore newMemoryDriverMappingStore() {
        return new MemoryDriverMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverMappingStore newCachedDriverMappingStore(DriverMappingStore inner, int ttl, Clock clock) {
        return new CachedDriverMappingStore(inner, Caches.<DriverMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DriverMapping> findDriverMappings(DriverMappingStore store, DriverMappingQuery query) {
        return query.apply(store.list());
    }
}
