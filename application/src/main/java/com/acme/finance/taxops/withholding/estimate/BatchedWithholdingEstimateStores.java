package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedWithholdingEstimateStores {
    private BatchedWithholdingEstimateStores() {}

    public static BatchedWithholdingEstimateStore newMemoryBatchedWithholdingEstimateStore() {
        return new MemoryBatchedWithholdingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedWithholdingEstimateStore newCachedBatchedWithholdingEstimateStore(BatchedWithholdingEstimateStore inner, int ttl, Clock clock) {
        return new CachedBatchedWithholdingEstimateStore(
                inner,
                Caches.<BatchedWithholdingEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedWithholdingEstimate> findBatchedWithholdingEstimates(BatchedWithholdingEstimateStore store, BatchedWithholdingEstimateQuery query) {
        return query.apply(store.list());
    }
}
