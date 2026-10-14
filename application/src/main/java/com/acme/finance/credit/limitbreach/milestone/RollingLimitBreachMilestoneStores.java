package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingLimitBreachMilestoneStores {
    private RollingLimitBreachMilestoneStores() {}

    public static RollingLimitBreachMilestoneStore newMemoryRollingLimitBreachMilestoneStore() {
        return new MemoryRollingLimitBreachMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingLimitBreachMilestoneStore newCachedRollingLimitBreachMilestoneStore(RollingLimitBreachMilestoneStore inner, int ttl, Clock clock) {
        return new CachedRollingLimitBreachMilestoneStore(
                inner,
                Caches.<RollingLimitBreachMilestone>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingLimitBreachMilestone> findRollingLimitBreachMilestones(RollingLimitBreachMilestoneStore store, RollingLimitBreachMilestoneQuery query) {
        return query.apply(store.list());
    }
}
