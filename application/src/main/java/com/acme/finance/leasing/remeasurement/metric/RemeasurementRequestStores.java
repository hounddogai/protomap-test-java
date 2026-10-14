package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementRequestStores {
    private RemeasurementRequestStores() {}

    public static RemeasurementRequestStore newMemoryRemeasurementRequestStore() {
        return new MemoryRemeasurementRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementRequestStore newCachedRemeasurementRequestStore(RemeasurementRequestStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementRequestStore(
                inner,
                Caches.<RemeasurementRequest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementRequest> findRemeasurementRequests(RemeasurementRequestStore store, RemeasurementRequestQuery query) {
        return query.apply(store.list());
    }
}
