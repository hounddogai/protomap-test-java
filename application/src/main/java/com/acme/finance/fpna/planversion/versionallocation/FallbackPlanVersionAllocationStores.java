package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPlanVersionAllocationStores {
    private FallbackPlanVersionAllocationStores() {}

    public static FallbackPlanVersionAllocationStore newMemoryFallbackPlanVersionAllocationStore() {
        return new MemoryFallbackPlanVersionAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPlanVersionAllocationStore newCachedFallbackPlanVersionAllocationStore(FallbackPlanVersionAllocationStore inner, int ttl, Clock clock) {
        return new CachedFallbackPlanVersionAllocationStore(
                inner,
                Caches.<FallbackPlanVersionAllocation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPlanVersionAllocation> findFallbackPlanVersionAllocations(FallbackPlanVersionAllocationStore store, FallbackPlanVersionAllocationQuery query) {
        return query.apply(store.list());
    }
}
