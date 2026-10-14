package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionTierStores {
    private PlanVersionTierStores() {}

    public static PlanVersionTierStore newMemoryPlanVersionTierStore() {
        return new MemoryPlanVersionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionTierStore newCachedPlanVersionTierStore(PlanVersionTierStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionTierStore(inner, Caches.<PlanVersionTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PlanVersionTier> findPlanVersionTiers(PlanVersionTierStore store, PlanVersionTierQuery query) {
        return query.apply(store.list());
    }
}
