package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationRollupStores {
    private ReconciliationRollupStores() {}

    public static ReconciliationRollupStore newMemoryReconciliationRollupStore() {
        return new MemoryReconciliationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationRollupStore newCachedReconciliationRollupStore(ReconciliationRollupStore inner, int ttl, Clock clock) {
        return new CachedReconciliationRollupStore(
                inner,
                Caches.<ReconciliationRollup>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationRollup> findReconciliationRollups(ReconciliationRollupStore store, ReconciliationRollupQuery query) {
        return query.apply(store.list());
    }
}
