package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationBaselineStores {
    private ReconciliationBaselineStores() {}

    public static ReconciliationBaselineStore newMemoryReconciliationBaselineStore() {
        return new MemoryReconciliationBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationBaselineStore newCachedReconciliationBaselineStore(ReconciliationBaselineStore inner, int ttl, Clock clock) {
        return new CachedReconciliationBaselineStore(
                inner,
                Caches.<ReconciliationBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationBaseline> findReconciliationBaselines(ReconciliationBaselineStore store, ReconciliationBaselineQuery query) {
        return query.apply(store.list());
    }
}
