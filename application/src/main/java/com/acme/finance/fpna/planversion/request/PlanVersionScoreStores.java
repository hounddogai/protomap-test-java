package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionScoreStores {
    private PlanVersionScoreStores() {}

    public static PlanVersionScoreStore newMemoryPlanVersionScoreStore() {
        return new MemoryPlanVersionScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionScoreStore newCachedPlanVersionScoreStore(PlanVersionScoreStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionScoreStore(inner, Caches.<PlanVersionScore>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PlanVersionScore> findPlanVersionScores(PlanVersionScoreStore store, PlanVersionScoreQuery query) {
        return query.apply(store.list());
    }
}
