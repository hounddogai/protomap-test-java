package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementMappingStores {
    private RemeasurementMappingStores() {}

    public static RemeasurementMappingStore newMemoryRemeasurementMappingStore() {
        return new MemoryRemeasurementMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementMappingStore newCachedRemeasurementMappingStore(RemeasurementMappingStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementMappingStore(
                inner,
                Caches.<RemeasurementMapping>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementMapping> findRemeasurementMappings(RemeasurementMappingStore store, RemeasurementMappingQuery query) {
        return query.apply(store.list());
    }
}
