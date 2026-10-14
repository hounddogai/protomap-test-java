package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionOverrideStores {
    private PlanVersionOverrideStores() {}

    public static PlanVersionOverrideStore newMemoryPlanVersionOverrideStore() {
        return new MemoryPlanVersionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionOverrideStore newCachedPlanVersionOverrideStore(PlanVersionOverrideStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionOverrideStore(
                inner,
                Caches.<PlanVersionOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionOverride> findPlanVersionOverrides(PlanVersionOverrideStore store, PlanVersionOverrideQuery query) {
        return query.apply(store.list());
    }
}
