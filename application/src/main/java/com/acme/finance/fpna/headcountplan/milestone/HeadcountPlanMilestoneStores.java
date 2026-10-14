package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanMilestoneStores {
    private HeadcountPlanMilestoneStores() {}

    public static HeadcountPlanMilestoneStore newMemoryHeadcountPlanMilestoneStore() {
        return new MemoryHeadcountPlanMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanMilestoneStore newCachedHeadcountPlanMilestoneStore(HeadcountPlanMilestoneStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanMilestoneStore(
                inner,
                Caches.<HeadcountPlanMilestone>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanMilestone> findHeadcountPlanMilestones(HeadcountPlanMilestoneStore store, HeadcountPlanMilestoneQuery query) {
        return query.apply(store.list());
    }
}
