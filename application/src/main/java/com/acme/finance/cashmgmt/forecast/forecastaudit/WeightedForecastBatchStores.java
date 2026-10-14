package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedForecastBatchStores {
    private WeightedForecastBatchStores() {}

    public static WeightedForecastBatchStore newMemoryWeightedForecastBatchStore() {
        return new MemoryWeightedForecastBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedForecastBatchStore newCachedWeightedForecastBatchStore(WeightedForecastBatchStore inner, int ttl, Clock clock) {
        return new CachedWeightedForecastBatchStore(
                inner,
                Caches.<WeightedForecastBatch>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedForecastBatch> findWeightedForecastBatches(WeightedForecastBatchStore store, WeightedForecastBatchQuery query) {
        return query.apply(store.list());
    }
}
