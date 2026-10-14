package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCashPositionRequestStores {
    private BatchedCashPositionRequestStores() {}

    public static BatchedCashPositionRequestStore newMemoryBatchedCashPositionRequestStore() {
        return new MemoryBatchedCashPositionRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCashPositionRequestStore newCachedBatchedCashPositionRequestStore(BatchedCashPositionRequestStore inner, int ttl, Clock clock) {
        return new CachedBatchedCashPositionRequestStore(
                inner,
                Caches.<BatchedCashPositionRequest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCashPositionRequest> findBatchedCashPositionRequests(BatchedCashPositionRequestStore store, BatchedCashPositionRequestQuery query) {
        return query.apply(store.list());
    }
}
