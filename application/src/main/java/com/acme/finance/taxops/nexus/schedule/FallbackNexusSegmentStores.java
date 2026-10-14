package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackNexusSegmentStores {
    private FallbackNexusSegmentStores() {}

    public static FallbackNexusSegmentStore newMemoryFallbackNexusSegmentStore() {
        return new MemoryFallbackNexusSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackNexusSegmentStore newCachedFallbackNexusSegmentStore(FallbackNexusSegmentStore inner, int ttl, Clock clock) {
        return new CachedFallbackNexusSegmentStore(
                inner,
                Caches.<FallbackNexusSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackNexusSegment> findFallbackNexusSegments(FallbackNexusSegmentStore store, FallbackNexusSegmentQuery query) {
        return query.apply(store.list());
    }
}
