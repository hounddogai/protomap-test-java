package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionBundleStores {
    private PlanVersionBundleStores() {}

    public static PlanVersionBundleStore newMemoryPlanVersionBundleStore() {
        return new MemoryPlanVersionBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionBundleStore newCachedPlanVersionBundleStore(PlanVersionBundleStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionBundleStore(inner, Caches.<PlanVersionBundle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PlanVersionBundle> findPlanVersionBundles(PlanVersionBundleStore store, PlanVersionBundleQuery query) {
        return query.apply(store.list());
    }
}
