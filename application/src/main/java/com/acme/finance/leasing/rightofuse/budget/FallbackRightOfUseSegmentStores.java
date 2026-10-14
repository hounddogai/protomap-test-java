package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackRightOfUseSegmentStores {
    private FallbackRightOfUseSegmentStores() {}

    public static FallbackRightOfUseSegmentStore newMemoryFallbackRightOfUseSegmentStore() {
        return new MemoryFallbackRightOfUseSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackRightOfUseSegmentStore newCachedFallbackRightOfUseSegmentStore(FallbackRightOfUseSegmentStore inner, int ttl, Clock clock) {
        return new CachedFallbackRightOfUseSegmentStore(
                inner,
                Caches.<FallbackRightOfUseSegment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackRightOfUseSegment> findFallbackRightOfUseSegments(FallbackRightOfUseSegmentStore store, FallbackRightOfUseSegmentQuery query) {
        return query.apply(store.list());
    }
}
