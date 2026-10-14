package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedForecastCheckpointStores {
    private WeightedForecastCheckpointStores() {}

    public static WeightedForecastCheckpointStore newMemoryWeightedForecastCheckpointStore() {
        return new MemoryWeightedForecastCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedForecastCheckpointStore newCachedWeightedForecastCheckpointStore(WeightedForecastCheckpointStore inner, int ttl, Clock clock) {
        return new CachedWeightedForecastCheckpointStore(
                inner,
                Caches.<WeightedForecastCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedForecastCheckpoint> findWeightedForecastCheckpoints(WeightedForecastCheckpointStore store, WeightedForecastCheckpointQuery query) {
        return query.apply(store.list());
    }
}
