package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalSweepSegmentStores {
    private RegionalSweepSegmentStores() {}

    public static RegionalSweepSegmentStore newMemoryRegionalSweepSegmentStore() {
        return new MemoryRegionalSweepSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalSweepSegmentStore newCachedRegionalSweepSegmentStore(RegionalSweepSegmentStore inner, int ttl, Clock clock) {
        return new CachedRegionalSweepSegmentStore(
                inner,
                Caches.<RegionalSweepSegment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalSweepSegment> findRegionalSweepSegments(RegionalSweepSegmentStore store, RegionalSweepSegmentQuery query) {
        return query.apply(store.list());
    }
}
