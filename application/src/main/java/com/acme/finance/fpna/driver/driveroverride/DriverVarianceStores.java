package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverVarianceStores {
    private DriverVarianceStores() {}

    public static DriverVarianceStore newMemoryDriverVarianceStore() {
        return new MemoryDriverVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverVarianceStore newCachedDriverVarianceStore(DriverVarianceStore inner, int ttl, Clock clock) {
        return new CachedDriverVarianceStore(inner, Caches.<DriverVariance>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DriverVariance> findDriverVariances(DriverVarianceStore store, DriverVarianceQuery query) {
        return query.apply(store.list());
    }
}
