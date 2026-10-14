package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedRemeasurementBatchStores {
    private WeightedRemeasurementBatchStores() {}

    public static WeightedRemeasurementBatchStore newMemoryWeightedRemeasurementBatchStore() {
        return new MemoryWeightedRemeasurementBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedRemeasurementBatchStore newCachedWeightedRemeasurementBatchStore(WeightedRemeasurementBatchStore inner, int ttl, Clock clock) {
        return new CachedWeightedRemeasurementBatchStore(
                inner,
                Caches.<WeightedRemeasurementBatch>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedRemeasurementBatch> findWeightedRemeasurementBatches(WeightedRemeasurementBatchStore store, WeightedRemeasurementBatchQuery query) {
        return query.apply(store.list());
    }
}
