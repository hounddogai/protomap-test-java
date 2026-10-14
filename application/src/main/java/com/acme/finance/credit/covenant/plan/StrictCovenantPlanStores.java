package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictCovenantPlanStores {
    private StrictCovenantPlanStores() {}

    public static StrictCovenantPlanStore newMemoryStrictCovenantPlanStore() {
        return new MemoryStrictCovenantPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictCovenantPlanStore newCachedStrictCovenantPlanStore(StrictCovenantPlanStore inner, int ttl, Clock clock) {
        return new CachedStrictCovenantPlanStore(inner, Caches.<StrictCovenantPlan>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<StrictCovenantPlan> findStrictCovenantPlans(StrictCovenantPlanStore store, StrictCovenantPlanQuery query) {
        return query.apply(store.list());
    }
}
