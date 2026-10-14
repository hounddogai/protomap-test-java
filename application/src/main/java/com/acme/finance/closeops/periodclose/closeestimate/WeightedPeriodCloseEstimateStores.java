package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPeriodCloseEstimateStores {
    private WeightedPeriodCloseEstimateStores() {}

    public static WeightedPeriodCloseEstimateStore newMemoryWeightedPeriodCloseEstimateStore() {
        return new MemoryWeightedPeriodCloseEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPeriodCloseEstimateStore newCachedWeightedPeriodCloseEstimateStore(WeightedPeriodCloseEstimateStore inner, int ttl, Clock clock) {
        return new CachedWeightedPeriodCloseEstimateStore(
                inner,
                Caches.<WeightedPeriodCloseEstimate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPeriodCloseEstimate> findWeightedPeriodCloseEstimates(WeightedPeriodCloseEstimateStore store, WeightedPeriodCloseEstimateQuery query) {
        return query.apply(store.list());
    }
}
