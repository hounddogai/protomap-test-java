package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationAssignmentStores {
    private ReconciliationAssignmentStores() {}

    public static ReconciliationAssignmentStore newMemoryReconciliationAssignmentStore() {
        return new MemoryReconciliationAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationAssignmentStore newCachedReconciliationAssignmentStore(ReconciliationAssignmentStore inner, int ttl, Clock clock) {
        return new CachedReconciliationAssignmentStore(
                inner,
                Caches.<ReconciliationAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationAssignment> findReconciliationAssignments(ReconciliationAssignmentStore store, ReconciliationAssignmentQuery query) {
        return query.apply(store.list());
    }
}
