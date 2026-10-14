package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionDigestStores {
    private PlanVersionDigestStores() {}

    public static PlanVersionDigestStore newMemoryPlanVersionDigestStore() {
        return new MemoryPlanVersionDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionDigestStore newCachedPlanVersionDigestStore(PlanVersionDigestStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionDigestStore(inner, Caches.<PlanVersionDigest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PlanVersionDigest> findPlanVersionDigests(PlanVersionDigestStore store, PlanVersionDigestQuery query) {
        return query.apply(store.list());
    }
}
