package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedBillingCheckpointStores {
    private BatchedBillingCheckpointStores() {}

    public static BatchedBillingCheckpointStore newMemoryBatchedBillingCheckpointStore() {
        return new MemoryBatchedBillingCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedBillingCheckpointStore newCachedBatchedBillingCheckpointStore(BatchedBillingCheckpointStore inner, int ttl, Clock clock) {
        return new CachedBatchedBillingCheckpointStore(
                inner,
                Caches.<BatchedBillingCheckpoint>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedBillingCheckpoint> findBatchedBillingCheckpoints(BatchedBillingCheckpointStore store, BatchedBillingCheckpointQuery query) {
        return query.apply(store.list());
    }
}
