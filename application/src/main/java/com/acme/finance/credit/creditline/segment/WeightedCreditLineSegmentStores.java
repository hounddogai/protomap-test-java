package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCreditLineSegmentStores {
    private WeightedCreditLineSegmentStores() {}

    public static WeightedCreditLineSegmentStore newMemoryWeightedCreditLineSegmentStore() {
        return new MemoryWeightedCreditLineSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCreditLineSegmentStore newCachedWeightedCreditLineSegmentStore(WeightedCreditLineSegmentStore inner, int ttl, Clock clock) {
        return new CachedWeightedCreditLineSegmentStore(
                inner,
                Caches.<WeightedCreditLineSegment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCreditLineSegment> findWeightedCreditLineSegments(WeightedCreditLineSegmentStore store, WeightedCreditLineSegmentQuery query) {
        return query.apply(store.list());
    }
}
