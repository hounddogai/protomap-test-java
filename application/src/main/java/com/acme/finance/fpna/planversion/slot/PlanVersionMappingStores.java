package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionMappingStores {
    private PlanVersionMappingStores() {}

    public static PlanVersionMappingStore newMemoryPlanVersionMappingStore() {
        return new MemoryPlanVersionMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionMappingStore newCachedPlanVersionMappingStore(PlanVersionMappingStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionMappingStore(inner, Caches.<PlanVersionMapping>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PlanVersionMapping> findPlanVersionMappings(PlanVersionMappingStore store, PlanVersionMappingQuery query) {
        return query.apply(store.list());
    }
}
