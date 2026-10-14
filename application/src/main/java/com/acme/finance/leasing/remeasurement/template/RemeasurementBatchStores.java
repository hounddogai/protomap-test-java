package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementBatchStores {
    private RemeasurementBatchStores() {}

    public static RemeasurementBatchStore newMemoryRemeasurementBatchStore() {
        return new MemoryRemeasurementBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementBatchStore newCachedRemeasurementBatchStore(RemeasurementBatchStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementBatchStore(inner, Caches.<RemeasurementBatch>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RemeasurementBatch> findRemeasurementBatches(RemeasurementBatchStore store, RemeasurementBatchQuery query) {
        return query.apply(store.list());
    }
}
