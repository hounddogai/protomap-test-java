package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolAllocationStores {
    private PoolAllocationStores() {}

    public static PoolAllocationStore newMemoryPoolAllocationStore() {
        return new MemoryPoolAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolAllocationStore newCachedPoolAllocationStore(PoolAllocationStore inner, int ttl, Clock clock) {
        return new CachedPoolAllocationStore(inner, Caches.<PoolAllocation>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PoolAllocation> findPoolAllocations(PoolAllocationStore store, PoolAllocationQuery query) {
        return query.apply(store.list());
    }
}
