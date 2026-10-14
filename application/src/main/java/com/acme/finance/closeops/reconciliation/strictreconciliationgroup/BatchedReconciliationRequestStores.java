package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedReconciliationRequestStores {
    private BatchedReconciliationRequestStores() {}

    public static BatchedReconciliationRequestStore newMemoryBatchedReconciliationRequestStore() {
        return new MemoryBatchedReconciliationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedReconciliationRequestStore newCachedBatchedReconciliationRequestStore(BatchedReconciliationRequestStore inner, int ttl, Clock clock) {
        return new CachedBatchedReconciliationRequestStore(
                inner,
                Caches.<BatchedReconciliationRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedReconciliationRequest> findBatchedReconciliationRequests(BatchedReconciliationRequestStore store, BatchedReconciliationRequestQuery query) {
        return query.apply(store.list());
    }
}
