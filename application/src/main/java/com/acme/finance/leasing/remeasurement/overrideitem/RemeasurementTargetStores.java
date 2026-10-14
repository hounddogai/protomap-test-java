package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementTargetStores {
    private RemeasurementTargetStores() {}

    public static RemeasurementTargetStore newMemoryRemeasurementTargetStore() {
        return new MemoryRemeasurementTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementTargetStore newCachedRemeasurementTargetStore(RemeasurementTargetStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementTargetStore(
                inner,
                Caches.<RemeasurementTarget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementTarget> findRemeasurementTargets(RemeasurementTargetStore store, RemeasurementTargetQuery query) {
        return query.apply(store.list());
    }
}
