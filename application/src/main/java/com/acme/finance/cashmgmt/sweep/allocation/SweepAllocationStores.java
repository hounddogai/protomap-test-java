package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepAllocationStores {
    private SweepAllocationStores() {}

    public static SweepAllocationStore newMemorySweepAllocationStore() {
        return new MemorySweepAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepAllocationStore newCachedSweepAllocationStore(SweepAllocationStore inner, int ttl, Clock clock) {
        return new CachedSweepAllocationStore(inner, Caches.<SweepAllocation>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SweepAllocation> findSweepAllocations(SweepAllocationStore store, SweepAllocationQuery query) {
        return query.apply(store.list());
    }
}
