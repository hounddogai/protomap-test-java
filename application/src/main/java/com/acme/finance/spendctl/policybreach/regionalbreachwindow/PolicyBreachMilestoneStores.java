package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachMilestoneStores {
    private PolicyBreachMilestoneStores() {}

    public static PolicyBreachMilestoneStore newMemoryPolicyBreachMilestoneStore() {
        return new MemoryPolicyBreachMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachMilestoneStore newCachedPolicyBreachMilestoneStore(PolicyBreachMilestoneStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachMilestoneStore(
                inner,
                Caches.<PolicyBreachMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachMilestone> findPolicyBreachMilestones(PolicyBreachMilestoneStore store, PolicyBreachMilestoneQuery query) {
        return query.apply(store.list());
    }
}
