package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedFilingEstimateStores {
    private WeightedFilingEstimateStores() {}

    public static WeightedFilingEstimateStore newMemoryWeightedFilingEstimateStore() {
        return new MemoryWeightedFilingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedFilingEstimateStore newCachedWeightedFilingEstimateStore(WeightedFilingEstimateStore inner, int ttl, Clock clock) {
        return new CachedWeightedFilingEstimateStore(
                inner,
                Caches.<WeightedFilingEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedFilingEstimate> findWeightedFilingEstimates(WeightedFilingEstimateStore store, WeightedFilingEstimateQuery query) {
        return query.apply(store.list());
    }
}
