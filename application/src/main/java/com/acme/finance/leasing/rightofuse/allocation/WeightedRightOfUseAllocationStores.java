package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedRightOfUseAllocationStores {
    private WeightedRightOfUseAllocationStores() {}

    public static WeightedRightOfUseAllocationStore newMemoryWeightedRightOfUseAllocationStore() {
        return new MemoryWeightedRightOfUseAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedRightOfUseAllocationStore newCachedWeightedRightOfUseAllocationStore(WeightedRightOfUseAllocationStore inner, int ttl, Clock clock) {
        return new CachedWeightedRightOfUseAllocationStore(
                inner,
                Caches.<WeightedRightOfUseAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedRightOfUseAllocation> findWeightedRightOfUseAllocations(WeightedRightOfUseAllocationStore store, WeightedRightOfUseAllocationQuery query) {
        return query.apply(store.list());
    }
}
