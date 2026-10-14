package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationWindowStores {
    private ReconciliationWindowStores() {}

    public static ReconciliationWindowStore newMemoryReconciliationWindowStore() {
        return new MemoryReconciliationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationWindowStore newCachedReconciliationWindowStore(ReconciliationWindowStore inner, int ttl, Clock clock) {
        return new CachedReconciliationWindowStore(
                inner,
                Caches.<ReconciliationWindow>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationWindow> findReconciliationWindows(ReconciliationWindowStore store, ReconciliationWindowQuery query) {
        return query.apply(store.list());
    }
}
