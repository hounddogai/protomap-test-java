package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualDistributionAllocationStores {
    private ManualDistributionAllocationStores() {}

    public static ManualDistributionAllocationStore newMemoryManualDistributionAllocationStore() {
        return new MemoryManualDistributionAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualDistributionAllocationStore newCachedManualDistributionAllocationStore(ManualDistributionAllocationStore inner, int ttl, Clock clock) {
        return new CachedManualDistributionAllocationStore(
                inner,
                Caches.<ManualDistributionAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualDistributionAllocation> findManualDistributionAllocations(ManualDistributionAllocationStore store, ManualDistributionAllocationQuery query) {
        return query.apply(store.list());
    }
}
