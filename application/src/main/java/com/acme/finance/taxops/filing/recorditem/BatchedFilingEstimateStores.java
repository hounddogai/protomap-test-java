package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedFilingEstimateStores {
    private BatchedFilingEstimateStores() {}

    public static BatchedFilingEstimateStore newMemoryBatchedFilingEstimateStore() {
        return new MemoryBatchedFilingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedFilingEstimateStore newCachedBatchedFilingEstimateStore(BatchedFilingEstimateStore inner, int ttl, Clock clock) {
        return new CachedBatchedFilingEstimateStore(
                inner,
                Caches.<BatchedFilingEstimate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedFilingEstimate> findBatchedFilingEstimates(BatchedFilingEstimateStore store, BatchedFilingEstimateQuery query) {
        return query.apply(store.list());
    }
}
