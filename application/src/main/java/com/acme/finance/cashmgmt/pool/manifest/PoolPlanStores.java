package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolPlanStores {
    private PoolPlanStores() {}

    public static PoolPlanStore newMemoryPoolPlanStore() {
        return new MemoryPoolPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolPlanStore newCachedPoolPlanStore(PoolPlanStore inner, int ttl, Clock clock) {
        return new CachedPoolPlanStore(inner, Caches.<PoolPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PoolPlan> findPoolPlans(PoolPlanStore store, PoolPlanQuery query) {
        return query.apply(store.list());
    }
}
