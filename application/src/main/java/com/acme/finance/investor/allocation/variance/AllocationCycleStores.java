package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationCycleStores {
    private AllocationCycleStores() {}

    public static AllocationCycleStore newMemoryAllocationCycleStore() {
        return new MemoryAllocationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationCycleStore newCachedAllocationCycleStore(AllocationCycleStore inner, int ttl, Clock clock) {
        return new CachedAllocationCycleStore(inner, Caches.<AllocationCycle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AllocationCycle> findAllocationCycles(AllocationCycleStore store, AllocationCycleQuery query) {
        return query.apply(store.list());
    }
}
