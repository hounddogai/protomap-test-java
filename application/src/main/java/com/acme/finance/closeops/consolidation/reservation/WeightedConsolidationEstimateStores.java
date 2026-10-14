package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedConsolidationEstimateStores {
    private WeightedConsolidationEstimateStores() {}

    public static WeightedConsolidationEstimateStore newMemoryWeightedConsolidationEstimateStore() {
        return new MemoryWeightedConsolidationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedConsolidationEstimateStore newCachedWeightedConsolidationEstimateStore(WeightedConsolidationEstimateStore inner, int ttl, Clock clock) {
        return new CachedWeightedConsolidationEstimateStore(
                inner,
                Caches.<WeightedConsolidationEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedConsolidationEstimate> findWeightedConsolidationEstimates(WeightedConsolidationEstimateStore store, WeightedConsolidationEstimateQuery query) {
        return query.apply(store.list());
    }
}
