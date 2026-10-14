package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavSegmentStores {
    private NavSegmentStores() {}

    public static NavSegmentStore newMemoryNavSegmentStore() {
        return new MemoryNavSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavSegmentStore newCachedNavSegmentStore(NavSegmentStore inner, int ttl, Clock clock) {
        return new CachedNavSegmentStore(inner, Caches.<NavSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NavSegment> findNavSegments(NavSegmentStore store, NavSegmentQuery query) {
        return query.apply(store.list());
    }
}
