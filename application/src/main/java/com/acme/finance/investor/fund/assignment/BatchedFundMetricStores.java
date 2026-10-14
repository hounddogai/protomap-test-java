package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedFundMetricStores {
    private BatchedFundMetricStores() {}

    public static BatchedFundMetricStore newMemoryBatchedFundMetricStore() {
        return new MemoryBatchedFundMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedFundMetricStore newCachedBatchedFundMetricStore(BatchedFundMetricStore inner, int ttl, Clock clock) {
        return new CachedBatchedFundMetricStore(inner, Caches.<BatchedFundMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BatchedFundMetric> findBatchedFundMetrics(BatchedFundMetricStore store, BatchedFundMetricQuery query) {
        return query.apply(store.list());
    }
}
