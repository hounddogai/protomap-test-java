package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationRequestStores {
    private ReconciliationRequestStores() {}

    public static ReconciliationRequestStore newMemoryReconciliationRequestStore() {
        return new MemoryReconciliationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationRequestStore newCachedReconciliationRequestStore(ReconciliationRequestStore inner, int ttl, Clock clock) {
        return new CachedReconciliationRequestStore(
                inner,
                Caches.<ReconciliationRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationRequest> findReconciliationRequests(ReconciliationRequestStore store, ReconciliationRequestQuery query) {
        return query.apply(store.list());
    }
}
