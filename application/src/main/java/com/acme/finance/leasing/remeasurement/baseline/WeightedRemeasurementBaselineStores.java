package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedRemeasurementBaselineStores {
    private WeightedRemeasurementBaselineStores() {}

    public static WeightedRemeasurementBaselineStore newMemoryWeightedRemeasurementBaselineStore() {
        return new MemoryWeightedRemeasurementBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedRemeasurementBaselineStore newCachedWeightedRemeasurementBaselineStore(WeightedRemeasurementBaselineStore inner, int ttl, Clock clock) {
        return new CachedWeightedRemeasurementBaselineStore(
                inner,
                Caches.<WeightedRemeasurementBaseline>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedRemeasurementBaseline> findWeightedRemeasurementBaselines(WeightedRemeasurementBaselineStore store, WeightedRemeasurementBaselineQuery query) {
        return query.apply(store.list());
    }
}
