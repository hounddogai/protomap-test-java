package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPlanVersionSegmentStores {
    private WeightedPlanVersionSegmentStores() {}

    public static WeightedPlanVersionSegmentStore newMemoryWeightedPlanVersionSegmentStore() {
        return new MemoryWeightedPlanVersionSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPlanVersionSegmentStore newCachedWeightedPlanVersionSegmentStore(WeightedPlanVersionSegmentStore inner, int ttl, Clock clock) {
        return new CachedWeightedPlanVersionSegmentStore(
                inner,
                Caches.<WeightedPlanVersionSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPlanVersionSegment> findWeightedPlanVersionSegments(WeightedPlanVersionSegmentStore store, WeightedPlanVersionSegmentQuery query) {
        return query.apply(store.list());
    }
}
