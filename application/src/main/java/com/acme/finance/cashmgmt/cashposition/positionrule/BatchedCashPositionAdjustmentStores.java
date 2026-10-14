package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCashPositionAdjustmentStores {
    private BatchedCashPositionAdjustmentStores() {}

    public static BatchedCashPositionAdjustmentStore newMemoryBatchedCashPositionAdjustmentStore() {
        return new MemoryBatchedCashPositionAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCashPositionAdjustmentStore newCachedBatchedCashPositionAdjustmentStore(BatchedCashPositionAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedBatchedCashPositionAdjustmentStore(
                inner,
                Caches.<BatchedCashPositionAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCashPositionAdjustment> findBatchedCashPositionAdjustments(BatchedCashPositionAdjustmentStore store, BatchedCashPositionAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
