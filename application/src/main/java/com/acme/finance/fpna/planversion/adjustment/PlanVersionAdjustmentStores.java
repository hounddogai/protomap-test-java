package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionAdjustmentStores {
    private PlanVersionAdjustmentStores() {}

    public static PlanVersionAdjustmentStore newMemoryPlanVersionAdjustmentStore() {
        return new MemoryPlanVersionAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionAdjustmentStore newCachedPlanVersionAdjustmentStore(PlanVersionAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionAdjustmentStore(
                inner,
                Caches.<PlanVersionAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionAdjustment> findPlanVersionAdjustments(PlanVersionAdjustmentStore store, PlanVersionAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
