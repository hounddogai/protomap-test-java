package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedTaxLotMetricStores {
    private BatchedTaxLotMetricStores() {}

    public static BatchedTaxLotMetricStore newMemoryBatchedTaxLotMetricStore() {
        return new MemoryBatchedTaxLotMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedTaxLotMetricStore newCachedBatchedTaxLotMetricStore(BatchedTaxLotMetricStore inner, int ttl, Clock clock) {
        return new CachedBatchedTaxLotMetricStore(inner, Caches.<BatchedTaxLotMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BatchedTaxLotMetric> findBatchedTaxLotMetrics(BatchedTaxLotMetricStore store, BatchedTaxLotMetricQuery query) {
        return query.apply(store.list());
    }
}
