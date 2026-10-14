package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedReconciliationSnapshotStores {
    private BatchedReconciliationSnapshotStores() {}

    public static BatchedReconciliationSnapshotStore newMemoryBatchedReconciliationSnapshotStore() {
        return new MemoryBatchedReconciliationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedReconciliationSnapshotStore newCachedBatchedReconciliationSnapshotStore(BatchedReconciliationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedBatchedReconciliationSnapshotStore(
                inner,
                Caches.<BatchedReconciliationSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedReconciliationSnapshot> findBatchedReconciliationSnapshots(BatchedReconciliationSnapshotStore store, BatchedReconciliationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
