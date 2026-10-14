package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementAdjustmentStores {
    private RemeasurementAdjustmentStores() {}

    public static RemeasurementAdjustmentStore newMemoryRemeasurementAdjustmentStore() {
        return new MemoryRemeasurementAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementAdjustmentStore newCachedRemeasurementAdjustmentStore(RemeasurementAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementAdjustmentStore(
                inner,
                Caches.<RemeasurementAdjustment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementAdjustment> findRemeasurementAdjustments(RemeasurementAdjustmentStore store, RemeasurementAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
