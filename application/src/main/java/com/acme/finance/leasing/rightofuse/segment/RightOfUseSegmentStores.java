package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseSegmentStores {
    private RightOfUseSegmentStores() {}

    public static RightOfUseSegmentStore newMemoryRightOfUseSegmentStore() {
        return new MemoryRightOfUseSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseSegmentStore newCachedRightOfUseSegmentStore(RightOfUseSegmentStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseSegmentStore(inner, Caches.<RightOfUseSegment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RightOfUseSegment> findRightOfUseSegments(RightOfUseSegmentStore store, RightOfUseSegmentQuery query) {
        return query.apply(store.list());
    }
}
