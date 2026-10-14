package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedEliminationVarianceStores {
    private WeightedEliminationVarianceStores() {}

    public static WeightedEliminationVarianceStore newMemoryWeightedEliminationVarianceStore() {
        return new MemoryWeightedEliminationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedEliminationVarianceStore newCachedWeightedEliminationVarianceStore(WeightedEliminationVarianceStore inner, int ttl, Clock clock) {
        return new CachedWeightedEliminationVarianceStore(
                inner,
                Caches.<WeightedEliminationVariance>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedEliminationVariance> findWeightedEliminationVariances(WeightedEliminationVarianceStore store, WeightedEliminationVarianceQuery query) {
        return query.apply(store.list());
    }
}
