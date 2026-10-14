package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictReconciliationWindowStores {
    private StrictReconciliationWindowStores() {}

    public static StrictReconciliationWindowStore newMemoryStrictReconciliationWindowStore() {
        return new MemoryStrictReconciliationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictReconciliationWindowStore newCachedStrictReconciliationWindowStore(StrictReconciliationWindowStore inner, int ttl, Clock clock) {
        return new CachedStrictReconciliationWindowStore(
                inner,
                Caches.<StrictReconciliationWindow>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictReconciliationWindow> findStrictReconciliationWindows(StrictReconciliationWindowStore store, StrictReconciliationWindowQuery query) {
        return query.apply(store.list());
    }
}
