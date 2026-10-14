package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementCheckpointStores {
    private RemeasurementCheckpointStores() {}

    public static RemeasurementCheckpointStore newMemoryRemeasurementCheckpointStore() {
        return new MemoryRemeasurementCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementCheckpointStore newCachedRemeasurementCheckpointStore(RemeasurementCheckpointStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementCheckpointStore(
                inner,
                Caches.<RemeasurementCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementCheckpoint> findRemeasurementCheckpoints(RemeasurementCheckpointStore store, RemeasurementCheckpointQuery query) {
        return query.apply(store.list());
    }
}
