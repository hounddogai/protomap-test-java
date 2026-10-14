package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementCycleStores {
    private RemeasurementCycleStores() {}

    public static RemeasurementCycleStore newMemoryRemeasurementCycleStore() {
        return new MemoryRemeasurementCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementCycleStore newCachedRemeasurementCycleStore(RemeasurementCycleStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementCycleStore(inner, Caches.<RemeasurementCycle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RemeasurementCycle> findRemeasurementCycles(RemeasurementCycleStore store, RemeasurementCycleQuery query) {
        return query.apply(store.list());
    }
}
