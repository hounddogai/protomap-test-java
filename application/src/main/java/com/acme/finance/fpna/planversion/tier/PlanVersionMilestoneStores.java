package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionMilestoneStores {
    private PlanVersionMilestoneStores() {}

    public static PlanVersionMilestoneStore newMemoryPlanVersionMilestoneStore() {
        return new MemoryPlanVersionMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionMilestoneStore newCachedPlanVersionMilestoneStore(PlanVersionMilestoneStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionMilestoneStore(
                inner,
                Caches.<PlanVersionMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionMilestone> findPlanVersionMilestones(PlanVersionMilestoneStore store, PlanVersionMilestoneQuery query) {
        return query.apply(store.list());
    }
}
