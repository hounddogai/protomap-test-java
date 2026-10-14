package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedSweepVarianceStores {
    private WeightedSweepVarianceStores() {}

    public static WeightedSweepVarianceStore newMemoryWeightedSweepVarianceStore() {
        return new MemoryWeightedSweepVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedSweepVarianceStore newCachedWeightedSweepVarianceStore(WeightedSweepVarianceStore inner, int ttl, Clock clock) {
        return new CachedWeightedSweepVarianceStore(
                inner,
                Caches.<WeightedSweepVariance>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedSweepVariance> findWeightedSweepVariances(WeightedSweepVarianceStore store, WeightedSweepVarianceQuery query) {
        return query.apply(store.list());
    }
}
