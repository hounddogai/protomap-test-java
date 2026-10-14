package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementRollupStores {
    private RemeasurementRollupStores() {}

    public static RemeasurementRollupStore newMemoryRemeasurementRollupStore() {
        return new MemoryRemeasurementRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementRollupStore newCachedRemeasurementRollupStore(RemeasurementRollupStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementRollupStore(inner, Caches.<RemeasurementRollup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RemeasurementRollup> findRemeasurementRollups(RemeasurementRollupStore store, RemeasurementRollupQuery query) {
        return query.apply(store.list());
    }
}
