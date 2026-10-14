package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationCycleStores {
    private ReconciliationCycleStores() {}

    public static ReconciliationCycleStore newMemoryReconciliationCycleStore() {
        return new MemoryReconciliationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationCycleStore newCachedReconciliationCycleStore(ReconciliationCycleStore inner, int ttl, Clock clock) {
        return new CachedReconciliationCycleStore(
                inner,
                Caches.<ReconciliationCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationCycle> findReconciliationCycles(ReconciliationCycleStore store, ReconciliationCycleQuery query) {
        return query.apply(store.list());
    }
}
