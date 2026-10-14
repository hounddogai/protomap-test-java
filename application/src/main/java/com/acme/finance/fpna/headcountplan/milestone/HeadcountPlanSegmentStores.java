package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanSegmentStores {
    private HeadcountPlanSegmentStores() {}

    public static HeadcountPlanSegmentStore newMemoryHeadcountPlanSegmentStore() {
        return new MemoryHeadcountPlanSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanSegmentStore newCachedHeadcountPlanSegmentStore(HeadcountPlanSegmentStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanSegmentStore(
                inner,
                Caches.<HeadcountPlanSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanSegment> findHeadcountPlanSegments(HeadcountPlanSegmentStore store, HeadcountPlanSegmentQuery query) {
        return query.apply(store.list());
    }
}
