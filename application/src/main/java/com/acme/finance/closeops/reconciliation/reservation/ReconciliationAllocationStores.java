package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationAllocationStores {
    private ReconciliationAllocationStores() {}

    public static ReconciliationAllocationStore newMemoryReconciliationAllocationStore() {
        return new MemoryReconciliationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationAllocationStore newCachedReconciliationAllocationStore(ReconciliationAllocationStore inner, int ttl, Clock clock) {
        return new CachedReconciliationAllocationStore(
                inner,
                Caches.<ReconciliationAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationAllocation> findReconciliationAllocations(ReconciliationAllocationStore store, ReconciliationAllocationQuery query) {
        return query.apply(store.list());
    }
}
