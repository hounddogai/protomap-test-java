package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementAssignmentStores {
    private RemeasurementAssignmentStores() {}

    public static RemeasurementAssignmentStore newMemoryRemeasurementAssignmentStore() {
        return new MemoryRemeasurementAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementAssignmentStore newCachedRemeasurementAssignmentStore(RemeasurementAssignmentStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementAssignmentStore(
                inner,
                Caches.<RemeasurementAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementAssignment> findRemeasurementAssignments(RemeasurementAssignmentStore store, RemeasurementAssignmentQuery query) {
        return query.apply(store.list());
    }
}
