package com.acme.finance.fpna.driver.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverAdjustmentStores {
    private DriverAdjustmentStores() {}

    public static DriverAdjustmentStore newMemoryDriverAdjustmentStore() {
        return new MemoryDriverAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverAdjustmentStore newCachedDriverAdjustmentStore(DriverAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedDriverAdjustmentStore(inner, Caches.<DriverAdjustment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DriverAdjustment> findDriverAdjustments(DriverAdjustmentStore store, DriverAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
