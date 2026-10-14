package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionVarianceStores {
    private PlanVersionVarianceStores() {}

    public static PlanVersionVarianceStore newMemoryPlanVersionVarianceStore() {
        return new MemoryPlanVersionVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionVarianceStore newCachedPlanVersionVarianceStore(PlanVersionVarianceStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionVarianceStore(
                inner,
                Caches.<PlanVersionVariance>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionVariance> findPlanVersionVariances(PlanVersionVarianceStore store, PlanVersionVarianceQuery query) {
        return query.apply(store.list());
    }
}
