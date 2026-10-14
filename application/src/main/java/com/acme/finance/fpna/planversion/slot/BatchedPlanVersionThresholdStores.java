package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPlanVersionThresholdStores {
    private BatchedPlanVersionThresholdStores() {}

    public static BatchedPlanVersionThresholdStore newMemoryBatchedPlanVersionThresholdStore() {
        return new MemoryBatchedPlanVersionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPlanVersionThresholdStore newCachedBatchedPlanVersionThresholdStore(BatchedPlanVersionThresholdStore inner, int ttl, Clock clock) {
        return new CachedBatchedPlanVersionThresholdStore(
                inner,
                Caches.<BatchedPlanVersionThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPlanVersionThreshold> findBatchedPlanVersionThresholds(BatchedPlanVersionThresholdStore store, BatchedPlanVersionThresholdQuery query) {
        return query.apply(store.list());
    }
}
