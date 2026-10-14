package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionRollupStores {
    private PlanVersionRollupStores() {}

    public static PlanVersionRollupStore newMemoryPlanVersionRollupStore() {
        return new MemoryPlanVersionRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionRollupStore newCachedPlanVersionRollupStore(PlanVersionRollupStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionRollupStore(inner, Caches.<PlanVersionRollup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PlanVersionRollup> findPlanVersionRollups(PlanVersionRollupStore store, PlanVersionRollupQuery query) {
        return query.apply(store.list());
    }
}
