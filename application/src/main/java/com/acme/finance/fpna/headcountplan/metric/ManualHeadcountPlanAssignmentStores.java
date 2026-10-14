package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualHeadcountPlanAssignmentStores {
    private ManualHeadcountPlanAssignmentStores() {}

    public static ManualHeadcountPlanAssignmentStore newMemoryManualHeadcountPlanAssignmentStore() {
        return new MemoryManualHeadcountPlanAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualHeadcountPlanAssignmentStore newCachedManualHeadcountPlanAssignmentStore(ManualHeadcountPlanAssignmentStore inner, int ttl, Clock clock) {
        return new CachedManualHeadcountPlanAssignmentStore(
                inner,
                Caches.<ManualHeadcountPlanAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualHeadcountPlanAssignment> findManualHeadcountPlanAssignments(ManualHeadcountPlanAssignmentStore store, ManualHeadcountPlanAssignmentQuery query) {
        return query.apply(store.list());
    }
}
