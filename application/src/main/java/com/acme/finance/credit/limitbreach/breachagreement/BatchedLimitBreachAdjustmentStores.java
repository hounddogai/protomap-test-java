package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedLimitBreachAdjustmentStores {
    private BatchedLimitBreachAdjustmentStores() {}

    public static BatchedLimitBreachAdjustmentStore newMemoryBatchedLimitBreachAdjustmentStore() {
        return new MemoryBatchedLimitBreachAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedLimitBreachAdjustmentStore newCachedBatchedLimitBreachAdjustmentStore(BatchedLimitBreachAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedBatchedLimitBreachAdjustmentStore(
                inner,
                Caches.<BatchedLimitBreachAdjustment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedLimitBreachAdjustment> findBatchedLimitBreachAdjustments(BatchedLimitBreachAdjustmentStore store, BatchedLimitBreachAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
