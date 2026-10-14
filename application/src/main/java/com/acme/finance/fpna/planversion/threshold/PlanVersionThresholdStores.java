package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionThresholdStores {
    private PlanVersionThresholdStores() {}

    public static PlanVersionThresholdStore newMemoryPlanVersionThresholdStore() {
        return new MemoryPlanVersionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionThresholdStore newCachedPlanVersionThresholdStore(PlanVersionThresholdStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionThresholdStore(
                inner,
                Caches.<PlanVersionThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionThreshold> findPlanVersionThresholds(PlanVersionThresholdStore store, PlanVersionThresholdQuery query) {
        return query.apply(store.list());
    }
}
