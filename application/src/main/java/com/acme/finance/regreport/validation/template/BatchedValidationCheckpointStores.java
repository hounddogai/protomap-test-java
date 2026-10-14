package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedValidationCheckpointStores {
    private BatchedValidationCheckpointStores() {}

    public static BatchedValidationCheckpointStore newMemoryBatchedValidationCheckpointStore() {
        return new MemoryBatchedValidationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedValidationCheckpointStore newCachedBatchedValidationCheckpointStore(BatchedValidationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedBatchedValidationCheckpointStore(
                inner,
                Caches.<BatchedValidationCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedValidationCheckpoint> findBatchedValidationCheckpoints(BatchedValidationCheckpointStore store, BatchedValidationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
