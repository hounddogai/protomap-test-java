package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachPlanStores {
    private PolicyBreachPlanStores() {}

    public static PolicyBreachPlanStore newMemoryPolicyBreachPlanStore() {
        return new MemoryPolicyBreachPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachPlanStore newCachedPolicyBreachPlanStore(PolicyBreachPlanStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachPlanStore(inner, Caches.<PolicyBreachPlan>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachPlan> findPolicyBreachPlans(PolicyBreachPlanStore store, PolicyBreachPlanQuery query) {
        return query.apply(store.list());
    }
}
