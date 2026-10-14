package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementAllocationStores {
    private RemeasurementAllocationStores() {}

    public static RemeasurementAllocationStore newMemoryRemeasurementAllocationStore() {
        return new MemoryRemeasurementAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementAllocationStore newCachedRemeasurementAllocationStore(RemeasurementAllocationStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementAllocationStore(
                inner,
                Caches.<RemeasurementAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementAllocation> findRemeasurementAllocations(RemeasurementAllocationStore store, RemeasurementAllocationQuery query) {
        return query.apply(store.list());
    }
}
