package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedFilingSummaryStores {
    private WeightedFilingSummaryStores() {}

    public static WeightedFilingSummaryStore newMemoryWeightedFilingSummaryStore() {
        return new MemoryWeightedFilingSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedFilingSummaryStore newCachedWeightedFilingSummaryStore(WeightedFilingSummaryStore inner, int ttl, Clock clock) {
        return new CachedWeightedFilingSummaryStore(
                inner,
                Caches.<WeightedFilingSummary>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedFilingSummary> findWeightedFilingSummaries(WeightedFilingSummaryStore store, WeightedFilingSummaryQuery query) {
        return query.apply(store.list());
    }
}
