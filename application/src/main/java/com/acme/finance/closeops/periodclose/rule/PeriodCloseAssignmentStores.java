package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseAssignmentStores {
    private PeriodCloseAssignmentStores() {}

    public static PeriodCloseAssignmentStore newMemoryPeriodCloseAssignmentStore() {
        return new MemoryPeriodCloseAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseAssignmentStore newCachedPeriodCloseAssignmentStore(PeriodCloseAssignmentStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseAssignmentStore(
                inner,
                Caches.<PeriodCloseAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PeriodCloseAssignment> findPeriodCloseAssignments(PeriodCloseAssignmentStore store, PeriodCloseAssignmentQuery query) {
        return query.apply(store.list());
    }
}
