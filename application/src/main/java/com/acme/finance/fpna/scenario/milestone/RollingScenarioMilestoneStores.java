package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingScenarioMilestoneStores {
    private RollingScenarioMilestoneStores() {}

    public static RollingScenarioMilestoneStore newMemoryRollingScenarioMilestoneStore() {
        return new MemoryRollingScenarioMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingScenarioMilestoneStore newCachedRollingScenarioMilestoneStore(RollingScenarioMilestoneStore inner, int ttl, Clock clock) {
        return new CachedRollingScenarioMilestoneStore(
                inner,
                Caches.<RollingScenarioMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingScenarioMilestone> findRollingScenarioMilestones(RollingScenarioMilestoneStore store, RollingScenarioMilestoneQuery query) {
        return query.apply(store.list());
    }
}
