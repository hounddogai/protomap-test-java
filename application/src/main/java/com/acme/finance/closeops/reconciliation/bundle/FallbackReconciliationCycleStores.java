package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackReconciliationCycleStores {
    private FallbackReconciliationCycleStores() {}

    public static FallbackReconciliationCycleStore newMemoryFallbackReconciliationCycleStore() {
        return new MemoryFallbackReconciliationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackReconciliationCycleStore newCachedFallbackReconciliationCycleStore(FallbackReconciliationCycleStore inner, int ttl, Clock clock) {
        return new CachedFallbackReconciliationCycleStore(
                inner,
                Caches.<FallbackReconciliationCycle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackReconciliationCycle> findFallbackReconciliationCycles(FallbackReconciliationCycleStore store, FallbackReconciliationCycleQuery query) {
        return query.apply(store.list());
    }
}
