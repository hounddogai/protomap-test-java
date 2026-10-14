package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationExceptionStores {
    private ReconciliationExceptionStores() {}

    public static ReconciliationExceptionStore newMemoryReconciliationExceptionStore() {
        return new MemoryReconciliationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationExceptionStore newCachedReconciliationExceptionStore(ReconciliationExceptionStore inner, int ttl, Clock clock) {
        return new CachedReconciliationExceptionStore(
                inner,
                Caches.<ReconciliationException>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationException> findReconciliationExceptions(ReconciliationExceptionStore store, ReconciliationExceptionQuery query) {
        return query.apply(store.list());
    }
}
