package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedRatingBatchStores {
    private WeightedRatingBatchStores() {}

    public static WeightedRatingBatchStore newMemoryWeightedRatingBatchStore() {
        return new MemoryWeightedRatingBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedRatingBatchStore newCachedWeightedRatingBatchStore(WeightedRatingBatchStore inner, int ttl, Clock clock) {
        return new CachedWeightedRatingBatchStore(
                inner,
                Caches.<WeightedRatingBatch>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedRatingBatch> findWeightedRatingBatches(WeightedRatingBatchStore store, WeightedRatingBatchQuery query) {
        return query.apply(store.list());
    }
}
