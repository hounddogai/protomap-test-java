package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusSegmentStores {
    private NexusSegmentStores() {}

    public static NexusSegmentStore newMemoryNexusSegmentStore() {
        return new MemoryNexusSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusSegmentStore newCachedNexusSegmentStore(NexusSegmentStore inner, int ttl, Clock clock) {
        return new CachedNexusSegmentStore(inner, Caches.<NexusSegment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NexusSegment> findNexusSegments(NexusSegmentStore store, NexusSegmentQuery query) {
        return query.apply(store.list());
    }
}
