package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedFilingBaselineStores {
    private BatchedFilingBaselineStores() {}

    public static BatchedFilingBaselineStore newMemoryBatchedFilingBaselineStore() {
        return new MemoryBatchedFilingBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedFilingBaselineStore newCachedBatchedFilingBaselineStore(BatchedFilingBaselineStore inner, int ttl, Clock clock) {
        return new CachedBatchedFilingBaselineStore(
                inner,
                Caches.<BatchedFilingBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedFilingBaseline> findBatchedFilingBaselines(BatchedFilingBaselineStore store, BatchedFilingBaselineQuery query) {
        return query.apply(store.list());
    }
}
