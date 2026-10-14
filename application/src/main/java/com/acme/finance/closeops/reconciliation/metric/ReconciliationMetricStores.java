package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationMetricStores {
    private ReconciliationMetricStores() {}

    public static ReconciliationMetricStore newMemoryReconciliationMetricStore() {
        return new MemoryReconciliationMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationMetricStore newCachedReconciliationMetricStore(ReconciliationMetricStore inner, int ttl, Clock clock) {
        return new CachedReconciliationMetricStore(
                inner,
                Caches.<ReconciliationMetric>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationMetric> findReconciliationMetrics(ReconciliationMetricStore store, ReconciliationMetricQuery query) {
        return query.apply(store.list());
    }
}
