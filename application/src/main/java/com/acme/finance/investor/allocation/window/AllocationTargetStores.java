package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationTargetStores {
    private AllocationTargetStores() {}

    public static AllocationTargetStore newMemoryAllocationTargetStore() {
        return new MemoryAllocationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationTargetStore newCachedAllocationTargetStore(AllocationTargetStore inner, int ttl, Clock clock) {
        return new CachedAllocationTargetStore(inner, Caches.<AllocationTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationTarget> findAllocationTargets(AllocationTargetStore store, AllocationTargetQuery query) {
        return query.apply(store.list());
    }
}
