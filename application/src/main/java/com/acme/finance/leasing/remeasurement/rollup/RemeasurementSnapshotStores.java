package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementSnapshotStores {
    private RemeasurementSnapshotStores() {}

    public static RemeasurementSnapshotStore newMemoryRemeasurementSnapshotStore() {
        return new MemoryRemeasurementSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementSnapshotStore newCachedRemeasurementSnapshotStore(RemeasurementSnapshotStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementSnapshotStore(
                inner,
                Caches.<RemeasurementSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementSnapshot> findRemeasurementSnapshots(RemeasurementSnapshotStore store, RemeasurementSnapshotQuery query) {
        return query.apply(store.list());
    }
}
