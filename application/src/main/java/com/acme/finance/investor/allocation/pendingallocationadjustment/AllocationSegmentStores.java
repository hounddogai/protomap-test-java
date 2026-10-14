package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationSegmentStores {
    private AllocationSegmentStores() {}

    public static AllocationSegmentStore newMemoryAllocationSegmentStore() {
        return new MemoryAllocationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationSegmentStore newCachedAllocationSegmentStore(AllocationSegmentStore inner, int ttl, Clock clock) {
        return new CachedAllocationSegmentStore(inner, Caches.<AllocationSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AllocationSegment> findAllocationSegments(AllocationSegmentStore store, AllocationSegmentQuery query) {
        return query.apply(store.list());
    }
}
