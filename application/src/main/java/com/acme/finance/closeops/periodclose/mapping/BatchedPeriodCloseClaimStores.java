package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPeriodCloseClaimStores {
    private BatchedPeriodCloseClaimStores() {}

    public static BatchedPeriodCloseClaimStore newMemoryBatchedPeriodCloseClaimStore() {
        return new MemoryBatchedPeriodCloseClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPeriodCloseClaimStore newCachedBatchedPeriodCloseClaimStore(BatchedPeriodCloseClaimStore inner, int ttl, Clock clock) {
        return new CachedBatchedPeriodCloseClaimStore(
                inner,
                Caches.<BatchedPeriodCloseClaim>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPeriodCloseClaim> findBatchedPeriodCloseClaims(BatchedPeriodCloseClaimStore store, BatchedPeriodCloseClaimQuery query) {
        return query.apply(store.list());
    }
}
