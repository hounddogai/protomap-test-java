package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackRemeasurementSnapshotStores {
    private FallbackRemeasurementSnapshotStores() {}

    public static FallbackRemeasurementSnapshotStore newMemoryFallbackRemeasurementSnapshotStore() {
        return new MemoryFallbackRemeasurementSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackRemeasurementSnapshotStore newCachedFallbackRemeasurementSnapshotStore(FallbackRemeasurementSnapshotStore inner, int ttl, Clock clock) {
        return new CachedFallbackRemeasurementSnapshotStore(
                inner,
                Caches.<FallbackRemeasurementSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackRemeasurementSnapshot> findFallbackRemeasurementSnapshots(FallbackRemeasurementSnapshotStore store, FallbackRemeasurementSnapshotQuery query) {
        return query.apply(store.list());
    }
}
