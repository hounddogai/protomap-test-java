package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPeriodCloseAllocationStores {
    private WeightedPeriodCloseAllocationStores() {}

    public static WeightedPeriodCloseAllocationStore newMemoryWeightedPeriodCloseAllocationStore() {
        return new MemoryWeightedPeriodCloseAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPeriodCloseAllocationStore newCachedWeightedPeriodCloseAllocationStore(WeightedPeriodCloseAllocationStore inner, int ttl, Clock clock) {
        return new CachedWeightedPeriodCloseAllocationStore(
                inner,
                Caches.<WeightedPeriodCloseAllocation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPeriodCloseAllocation> findWeightedPeriodCloseAllocations(WeightedPeriodCloseAllocationStore store, WeightedPeriodCloseAllocationQuery query) {
        return query.apply(store.list());
    }
}
