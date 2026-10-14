package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanAssignmentStores {
    private HeadcountPlanAssignmentStores() {}

    public static HeadcountPlanAssignmentStore newMemoryHeadcountPlanAssignmentStore() {
        return new MemoryHeadcountPlanAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanAssignmentStore newCachedHeadcountPlanAssignmentStore(HeadcountPlanAssignmentStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanAssignmentStore(
                inner,
                Caches.<HeadcountPlanAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanAssignment> findHeadcountPlanAssignments(HeadcountPlanAssignmentStore store, HeadcountPlanAssignmentQuery query) {
        return query.apply(store.list());
    }
}
