package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolSegmentStores {
    private PoolSegmentStores() {}

    public static PoolSegmentStore newMemoryPoolSegmentStore() {
        return new MemoryPoolSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolSegmentStore newCachedPoolSegmentStore(PoolSegmentStore inner, int ttl, Clock clock) {
        return new CachedPoolSegmentStore(inner, Caches.<PoolSegment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PoolSegment> findPoolSegments(PoolSegmentStore store, PoolSegmentQuery query) {
        return query.apply(store.list());
    }
}
