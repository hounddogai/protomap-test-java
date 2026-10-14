package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedAmortizationSummaryStores {
    private BatchedAmortizationSummaryStores() {}

    public static BatchedAmortizationSummaryStore newMemoryBatchedAmortizationSummaryStore() {
        return new MemoryBatchedAmortizationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedAmortizationSummaryStore newCachedBatchedAmortizationSummaryStore(BatchedAmortizationSummaryStore inner, int ttl, Clock clock) {
        return new CachedBatchedAmortizationSummaryStore(
                inner,
                Caches.<BatchedAmortizationSummary>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedAmortizationSummary> findBatchedAmortizationSummaries(BatchedAmortizationSummaryStore store, BatchedAmortizationSummaryQuery query) {
        return query.apply(store.list());
    }
}
