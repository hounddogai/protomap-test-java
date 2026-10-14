package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedBankStatementMetricStores {
    private BatchedBankStatementMetricStores() {}

    public static BatchedBankStatementMetricStore newMemoryBatchedBankStatementMetricStore() {
        return new MemoryBatchedBankStatementMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedBankStatementMetricStore newCachedBatchedBankStatementMetricStore(BatchedBankStatementMetricStore inner, int ttl, Clock clock) {
        return new CachedBatchedBankStatementMetricStore(
                inner,
                Caches.<BatchedBankStatementMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedBankStatementMetric> findBatchedBankStatementMetrics(BatchedBankStatementMetricStore store, BatchedBankStatementMetricQuery query) {
        return query.apply(store.list());
    }
}
