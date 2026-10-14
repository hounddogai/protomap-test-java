package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantPlanStores {
    private CovenantPlanStores() {}

    public static CovenantPlanStore newMemoryCovenantPlanStore() {
        return new MemoryCovenantPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantPlanStore newCachedCovenantPlanStore(CovenantPlanStore inner, int ttl, Clock clock) {
        return new CachedCovenantPlanStore(inner, Caches.<CovenantPlan>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CovenantPlan> findCovenantPlans(CovenantPlanStore store, CovenantPlanQuery query) {
        return query.apply(store.list());
    }
}
