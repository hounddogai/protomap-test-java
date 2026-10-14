package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultHeadcountPlanAssignmentStores {
    private DefaultHeadcountPlanAssignmentStores() {}

    public static DefaultHeadcountPlanAssignmentStore newMemoryDefaultHeadcountPlanAssignmentStore() {
        return new MemoryDefaultHeadcountPlanAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultHeadcountPlanAssignmentStore newCachedDefaultHeadcountPlanAssignmentStore(DefaultHeadcountPlanAssignmentStore inner, int ttl, Clock clock) {
        return new CachedDefaultHeadcountPlanAssignmentStore(
                inner,
                Caches.<DefaultHeadcountPlanAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultHeadcountPlanAssignment> findDefaultHeadcountPlanAssignments(DefaultHeadcountPlanAssignmentStore store, DefaultHeadcountPlanAssignmentQuery query) {
        return query.apply(store.list());
    }
}
