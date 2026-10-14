package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCashPositionSegmentStores {
    private WeightedCashPositionSegmentStores() {}

    public static WeightedCashPositionSegmentStore newMemoryWeightedCashPositionSegmentStore() {
        return new MemoryWeightedCashPositionSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCashPositionSegmentStore newCachedWeightedCashPositionSegmentStore(WeightedCashPositionSegmentStore inner, int ttl, Clock clock) {
        return new CachedWeightedCashPositionSegmentStore(
                inner,
                Caches.<WeightedCashPositionSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCashPositionSegment> findWeightedCashPositionSegments(WeightedCashPositionSegmentStore store, WeightedCashPositionSegmentQuery query) {
        return query.apply(store.list());
    }
}
