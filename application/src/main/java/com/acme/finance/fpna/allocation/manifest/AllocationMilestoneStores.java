package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationMilestoneStores {
    private AllocationMilestoneStores() {}

    public static AllocationMilestoneStore newMemoryAllocationMilestoneStore() {
        return new MemoryAllocationMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationMilestoneStore newCachedAllocationMilestoneStore(AllocationMilestoneStore inner, int ttl, Clock clock) {
        return new CachedAllocationMilestoneStore(
                inner,
                Caches.<AllocationMilestone>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AllocationMilestone> findAllocationMilestones(AllocationMilestoneStore store, AllocationMilestoneQuery query) {
        return query.apply(store.list());
    }
}
