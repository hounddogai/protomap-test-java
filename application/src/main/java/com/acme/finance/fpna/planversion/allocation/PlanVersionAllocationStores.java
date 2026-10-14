package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionAllocationStores {
    private PlanVersionAllocationStores() {}

    public static PlanVersionAllocationStore newMemoryPlanVersionAllocationStore() {
        return new MemoryPlanVersionAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionAllocationStore newCachedPlanVersionAllocationStore(PlanVersionAllocationStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionAllocationStore(
                inner,
                Caches.<PlanVersionAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionAllocation> findPlanVersionAllocations(PlanVersionAllocationStore store, PlanVersionAllocationQuery query) {
        return query.apply(store.list());
    }
}
