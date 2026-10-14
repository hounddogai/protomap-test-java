package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepSegmentStores {
    private SweepSegmentStores() {}

    public static SweepSegmentStore newMemorySweepSegmentStore() {
        return new MemorySweepSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepSegmentStore newCachedSweepSegmentStore(SweepSegmentStore inner, int ttl, Clock clock) {
        return new CachedSweepSegmentStore(inner, Caches.<SweepSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SweepSegment> findSweepSegments(SweepSegmentStore store, SweepSegmentQuery query) {
        return query.apply(store.list());
    }
}
