package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingRemeasurementMappingStores {
    private RollingRemeasurementMappingStores() {}

    public static RollingRemeasurementMappingStore newMemoryRollingRemeasurementMappingStore() {
        return new MemoryRollingRemeasurementMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingRemeasurementMappingStore newCachedRollingRemeasurementMappingStore(RollingRemeasurementMappingStore inner, int ttl, Clock clock) {
        return new CachedRollingRemeasurementMappingStore(
                inner,
                Caches.<RollingRemeasurementMapping>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingRemeasurementMapping> findRollingRemeasurementMappings(RollingRemeasurementMappingStore store, RollingRemeasurementMappingQuery query) {
        return query.apply(store.list());
    }
}
