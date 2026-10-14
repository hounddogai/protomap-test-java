package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingSweepAllocationStores {
    private RollingSweepAllocationStores() {}

    public static RollingSweepAllocationStore newMemoryRollingSweepAllocationStore() {
        return new MemoryRollingSweepAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingSweepAllocationStore newCachedRollingSweepAllocationStore(RollingSweepAllocationStore inner, int ttl, Clock clock) {
        return new CachedRollingSweepAllocationStore(
                inner,
                Caches.<RollingSweepAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingSweepAllocation> findRollingSweepAllocations(RollingSweepAllocationStore store, RollingSweepAllocationQuery query) {
        return query.apply(store.list());
    }
}
