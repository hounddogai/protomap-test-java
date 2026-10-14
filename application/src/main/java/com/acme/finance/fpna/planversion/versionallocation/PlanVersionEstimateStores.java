package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionEstimateStores {
    private PlanVersionEstimateStores() {}

    public static PlanVersionEstimateStore newMemoryPlanVersionEstimateStore() {
        return new MemoryPlanVersionEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionEstimateStore newCachedPlanVersionEstimateStore(PlanVersionEstimateStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionEstimateStore(
                inner,
                Caches.<PlanVersionEstimate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionEstimate> findPlanVersionEstimates(PlanVersionEstimateStore store, PlanVersionEstimateQuery query) {
        return query.apply(store.list());
    }
}
