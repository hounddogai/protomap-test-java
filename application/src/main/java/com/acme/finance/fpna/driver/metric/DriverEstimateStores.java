package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverEstimateStores {
    private DriverEstimateStores() {}

    public static DriverEstimateStore newMemoryDriverEstimateStore() {
        return new MemoryDriverEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverEstimateStore newCachedDriverEstimateStore(DriverEstimateStore inner, int ttl, Clock clock) {
        return new CachedDriverEstimateStore(inner, Caches.<DriverEstimate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DriverEstimate> findDriverEstimates(DriverEstimateStore store, DriverEstimateQuery query) {
        return query.apply(store.list());
    }
}
