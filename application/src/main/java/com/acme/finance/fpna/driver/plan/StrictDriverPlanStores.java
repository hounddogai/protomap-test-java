package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDriverPlanStores {
    private StrictDriverPlanStores() {}

    public static StrictDriverPlanStore newMemoryStrictDriverPlanStore() {
        return new MemoryStrictDriverPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDriverPlanStore newCachedStrictDriverPlanStore(StrictDriverPlanStore inner, int ttl, Clock clock) {
        return new CachedStrictDriverPlanStore(inner, Caches.<StrictDriverPlan>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<StrictDriverPlan> findStrictDriverPlans(StrictDriverPlanStore store, StrictDriverPlanQuery query) {
        return query.apply(store.list());
    }
}
