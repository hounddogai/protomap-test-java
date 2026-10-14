package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepPlanStores {
    private SweepPlanStores() {}

    public static SweepPlanStore newMemorySweepPlanStore() {
        return new MemorySweepPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepPlanStore newCachedSweepPlanStore(SweepPlanStore inner, int ttl, Clock clock) {
        return new CachedSweepPlanStore(inner, Caches.<SweepPlan>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SweepPlan> findSweepPlans(SweepPlanStore store, SweepPlanQuery query) {
        return query.apply(store.list());
    }
}
