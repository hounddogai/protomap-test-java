package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationPlanStores {
    private AllocationPlanStores() {}

    public static AllocationPlanStore newMemoryAllocationPlanStore() {
        return new MemoryAllocationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationPlanStore newCachedAllocationPlanStore(AllocationPlanStore inner, int ttl, Clock clock) {
        return new CachedAllocationPlanStore(inner, Caches.<AllocationPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AllocationPlan> findAllocationPlans(AllocationPlanStore store, AllocationPlanQuery query) {
        return query.apply(store.list());
    }
}
