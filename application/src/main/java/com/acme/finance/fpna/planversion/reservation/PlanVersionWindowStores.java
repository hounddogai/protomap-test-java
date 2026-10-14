package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionWindowStores {
    private PlanVersionWindowStores() {}

    public static PlanVersionWindowStore newMemoryPlanVersionWindowStore() {
        return new MemoryPlanVersionWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionWindowStore newCachedPlanVersionWindowStore(PlanVersionWindowStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionWindowStore(inner, Caches.<PlanVersionWindow>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PlanVersionWindow> findPlanVersionWindows(PlanVersionWindowStore store, PlanVersionWindowQuery query) {
        return query.apply(store.list());
    }
}
