package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementSegmentStores {
    private RemeasurementSegmentStores() {}

    public static RemeasurementSegmentStore newMemoryRemeasurementSegmentStore() {
        return new MemoryRemeasurementSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementSegmentStore newCachedRemeasurementSegmentStore(RemeasurementSegmentStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementSegmentStore(
                inner,
                Caches.<RemeasurementSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementSegment> findRemeasurementSegments(RemeasurementSegmentStore store, RemeasurementSegmentQuery query) {
        return query.apply(store.list());
    }
}
