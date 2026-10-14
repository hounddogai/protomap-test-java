package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationMilestoneStores {
    private ReconciliationMilestoneStores() {}

    public static ReconciliationMilestoneStore newMemoryReconciliationMilestoneStore() {
        return new MemoryReconciliationMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationMilestoneStore newCachedReconciliationMilestoneStore(ReconciliationMilestoneStore inner, int ttl, Clock clock) {
        return new CachedReconciliationMilestoneStore(
                inner,
                Caches.<ReconciliationMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationMilestone> findReconciliationMilestones(ReconciliationMilestoneStore store, ReconciliationMilestoneQuery query) {
        return query.apply(store.list());
    }
}
