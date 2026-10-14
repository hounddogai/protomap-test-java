package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCreditLinePlanStores {
    private BatchedCreditLinePlanStores() {}

    public static BatchedCreditLinePlanStore newMemoryBatchedCreditLinePlanStore() {
        return new MemoryBatchedCreditLinePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCreditLinePlanStore newCachedBatchedCreditLinePlanStore(BatchedCreditLinePlanStore inner, int ttl, Clock clock) {
        return new CachedBatchedCreditLinePlanStore(
                inner,
                Caches.<BatchedCreditLinePlan>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCreditLinePlan> findBatchedCreditLinePlans(BatchedCreditLinePlanStore store, BatchedCreditLinePlanQuery query) {
        return query.apply(store.list());
    }
}
