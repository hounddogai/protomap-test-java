package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationMappingStores {
    private AllocationMappingStores() {}

    public static AllocationMappingStore newMemoryAllocationMappingStore() {
        return new MemoryAllocationMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationMappingStore newCachedAllocationMappingStore(AllocationMappingStore inner, int ttl, Clock clock) {
        return new CachedAllocationMappingStore(inner, Caches.<AllocationMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AllocationMapping> findAllocationMappings(AllocationMappingStore store, AllocationMappingQuery query) {
        return query.apply(store.list());
    }
}
