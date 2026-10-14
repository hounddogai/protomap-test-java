package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionSegmentStores {
    private PlanVersionSegmentStores() {}

    public static PlanVersionSegmentStore newMemoryPlanVersionSegmentStore() {
        return new MemoryPlanVersionSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionSegmentStore newCachedPlanVersionSegmentStore(PlanVersionSegmentStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionSegmentStore(inner, Caches.<PlanVersionSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PlanVersionSegment> findPlanVersionSegments(PlanVersionSegmentStore store, PlanVersionSegmentQuery query) {
        return query.apply(store.list());
    }
}
