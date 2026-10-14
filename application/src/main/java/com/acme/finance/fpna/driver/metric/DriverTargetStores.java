package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverTargetStores {
    private DriverTargetStores() {}

    public static DriverTargetStore newMemoryDriverTargetStore() {
        return new MemoryDriverTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverTargetStore newCachedDriverTargetStore(DriverTargetStore inner, int ttl, Clock clock) {
        return new CachedDriverTargetStore(inner, Caches.<DriverTarget>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DriverTarget> findDriverTargets(DriverTargetStore store, DriverTargetQuery query) {
        return query.apply(store.list());
    }
}
