package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionRuleStores {
    private PlanVersionRuleStores() {}

    public static PlanVersionRuleStore newMemoryPlanVersionRuleStore() {
        return new MemoryPlanVersionRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionRuleStore newCachedPlanVersionRuleStore(PlanVersionRuleStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionRuleStore(inner, Caches.<PlanVersionRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PlanVersionRule> findPlanVersionRules(PlanVersionRuleStore store, PlanVersionRuleQuery query) {
        return query.apply(store.list());
    }
}
