package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPurchaseCardAssignmentStores {
    private BatchedPurchaseCardAssignmentStores() {}

    public static BatchedPurchaseCardAssignmentStore newMemoryBatchedPurchaseCardAssignmentStore() {
        return new MemoryBatchedPurchaseCardAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPurchaseCardAssignmentStore newCachedBatchedPurchaseCardAssignmentStore(BatchedPurchaseCardAssignmentStore inner, int ttl, Clock clock) {
        return new CachedBatchedPurchaseCardAssignmentStore(
                inner,
                Caches.<BatchedPurchaseCardAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPurchaseCardAssignment> findBatchedPurchaseCardAssignments(BatchedPurchaseCardAssignmentStore store, BatchedPurchaseCardAssignmentQuery query) {
        return query.apply(store.list());
    }
}
