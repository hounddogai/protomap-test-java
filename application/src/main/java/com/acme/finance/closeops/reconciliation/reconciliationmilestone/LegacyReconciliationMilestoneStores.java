package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyReconciliationMilestoneStores {
    private LegacyReconciliationMilestoneStores() {}

    public static LegacyReconciliationMilestoneStore newMemoryLegacyReconciliationMilestoneStore() {
        return new MemoryLegacyReconciliationMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyReconciliationMilestoneStore newCachedLegacyReconciliationMilestoneStore(LegacyReconciliationMilestoneStore inner, int ttl, Clock clock) {
        return new CachedLegacyReconciliationMilestoneStore(
                inner,
                Caches.<LegacyReconciliationMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyReconciliationMilestone> findLegacyReconciliationMilestones(LegacyReconciliationMilestoneStore store, LegacyReconciliationMilestoneQuery query) {
        return query.apply(store.list());
    }
}
