package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalReconciliationCycleStores {
    private GlobalReconciliationCycleStores() {}

    public static GlobalReconciliationCycleStore newMemoryGlobalReconciliationCycleStore() {
        return new MemoryGlobalReconciliationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalReconciliationCycleStore newCachedGlobalReconciliationCycleStore(GlobalReconciliationCycleStore inner, int ttl, Clock clock) {
        return new CachedGlobalReconciliationCycleStore(
                inner,
                Caches.<GlobalReconciliationCycle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalReconciliationCycle> findGlobalReconciliationCycles(GlobalReconciliationCycleStore store, GlobalReconciliationCycleQuery query) {
        return query.apply(store.list());
    }
}
