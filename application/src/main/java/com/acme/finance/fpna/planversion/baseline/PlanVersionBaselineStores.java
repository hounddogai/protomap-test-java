package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionBaselineStores {
    private PlanVersionBaselineStores() {}

    public static PlanVersionBaselineStore newMemoryPlanVersionBaselineStore() {
        return new MemoryPlanVersionBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionBaselineStore newCachedPlanVersionBaselineStore(PlanVersionBaselineStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionBaselineStore(
                inner,
                Caches.<PlanVersionBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionBaseline> findPlanVersionBaselines(PlanVersionBaselineStore store, PlanVersionBaselineQuery query) {
        return query.apply(store.list());
    }
}
