package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedValidationThresholdStores {
    private BatchedValidationThresholdStores() {}

    public static BatchedValidationThresholdStore newMemoryBatchedValidationThresholdStore() {
        return new MemoryBatchedValidationThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedValidationThresholdStore newCachedBatchedValidationThresholdStore(BatchedValidationThresholdStore inner, int ttl, Clock clock) {
        return new CachedBatchedValidationThresholdStore(
                inner,
                Caches.<BatchedValidationThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedValidationThreshold> findBatchedValidationThresholds(BatchedValidationThresholdStore store, BatchedValidationThresholdQuery query) {
        return query.apply(store.list());
    }
}
