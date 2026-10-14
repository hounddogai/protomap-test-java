package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationOverrideStores {
    private AllocationOverrideStores() {}

    public static AllocationOverrideStore newMemoryAllocationOverrideStore() {
        return new MemoryAllocationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationOverrideStore newCachedAllocationOverrideStore(AllocationOverrideStore inner, int ttl, Clock clock) {
        return new CachedAllocationOverrideStore(inner, Caches.<AllocationOverride>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AllocationOverride> findAllocationOverrides(AllocationOverrideStore store, AllocationOverrideQuery query) {
        return query.apply(store.list());
    }
}
