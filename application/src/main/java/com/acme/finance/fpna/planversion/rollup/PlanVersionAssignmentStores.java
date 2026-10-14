package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionAssignmentStores {
    private PlanVersionAssignmentStores() {}

    public static PlanVersionAssignmentStore newMemoryPlanVersionAssignmentStore() {
        return new MemoryPlanVersionAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionAssignmentStore newCachedPlanVersionAssignmentStore(PlanVersionAssignmentStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionAssignmentStore(
                inner,
                Caches.<PlanVersionAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionAssignment> findPlanVersionAssignments(PlanVersionAssignmentStore store, PlanVersionAssignmentQuery query) {
        return query.apply(store.list());
    }
}
