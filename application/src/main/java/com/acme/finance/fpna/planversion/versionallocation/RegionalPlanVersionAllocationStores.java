package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalPlanVersionAllocationStores {
    private RegionalPlanVersionAllocationStores() {}

    public static RegionalPlanVersionAllocationStore newMemoryRegionalPlanVersionAllocationStore() {
        return new MemoryRegionalPlanVersionAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalPlanVersionAllocationStore newCachedRegionalPlanVersionAllocationStore(RegionalPlanVersionAllocationStore inner, int ttl, Clock clock) {
        return new CachedRegionalPlanVersionAllocationStore(
                inner,
                Caches.<RegionalPlanVersionAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalPlanVersionAllocation> findRegionalPlanVersionAllocations(RegionalPlanVersionAllocationStore store, RegionalPlanVersionAllocationQuery query) {
        return query.apply(store.list());
    }
}
