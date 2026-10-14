package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverThresholdStores {
    private DriverThresholdStores() {}

    public static DriverThresholdStore newMemoryDriverThresholdStore() {
        return new MemoryDriverThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverThresholdStore newCachedDriverThresholdStore(DriverThresholdStore inner, int ttl, Clock clock) {
        return new CachedDriverThresholdStore(inner, Caches.<DriverThreshold>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DriverThreshold> findDriverThresholds(DriverThresholdStore store, DriverThresholdQuery query) {
        return query.apply(store.list());
    }
}
