package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationVarianceStores {
    private ReconciliationVarianceStores() {}

    public static ReconciliationVarianceStore newMemoryReconciliationVarianceStore() {
        return new MemoryReconciliationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationVarianceStore newCachedReconciliationVarianceStore(ReconciliationVarianceStore inner, int ttl, Clock clock) {
        return new CachedReconciliationVarianceStore(
                inner,
                Caches.<ReconciliationVariance>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationVariance> findReconciliationVariances(ReconciliationVarianceStore store, ReconciliationVarianceQuery query) {
        return query.apply(store.list());
    }
}
