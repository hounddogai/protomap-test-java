package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionRequestStores {
    private PlanVersionRequestStores() {}

    public static PlanVersionRequestStore newMemoryPlanVersionRequestStore() {
        return new MemoryPlanVersionRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionRequestStore newCachedPlanVersionRequestStore(PlanVersionRequestStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionRequestStore(inner, Caches.<PlanVersionRequest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PlanVersionRequest> findPlanVersionRequests(PlanVersionRequestStore store, PlanVersionRequestQuery query) {
        return query.apply(store.list());
    }
}
