package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAllocationSegmentStores {
    private RegionalAllocationSegmentStores() {}

    public static RegionalAllocationSegmentStore newMemoryRegionalAllocationSegmentStore() {
        return new MemoryRegionalAllocationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAllocationSegmentStore newCachedRegionalAllocationSegmentStore(RegionalAllocationSegmentStore inner, int ttl, Clock clock) {
        return new CachedRegionalAllocationSegmentStore(
                inner,
                Caches.<RegionalAllocationSegment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAllocationSegment> findRegionalAllocationSegments(RegionalAllocationSegmentStore store, RegionalAllocationSegmentQuery query) {
        return query.apply(store.list());
    }
}
