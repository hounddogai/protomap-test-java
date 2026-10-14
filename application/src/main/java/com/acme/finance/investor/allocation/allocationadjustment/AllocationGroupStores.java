package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationGroupStores {
    private AllocationGroupStores() {}

    public static AllocationGroupStore newMemoryAllocationGroupStore() {
        return new MemoryAllocationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationGroupStore newCachedAllocationGroupStore(AllocationGroupStore inner, int ttl, Clock clock) {
        return new CachedAllocationGroupStore(inner, Caches.<AllocationGroup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AllocationGroup> findAllocationGroups(AllocationGroupStore store, AllocationGroupQuery query) {
        return query.apply(store.list());
    }
}
