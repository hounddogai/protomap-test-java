package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedForecastSegmentStores {
    private WeightedForecastSegmentStores() {}

    public static WeightedForecastSegmentStore newMemoryWeightedForecastSegmentStore() {
        return new MemoryWeightedForecastSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedForecastSegmentStore newCachedWeightedForecastSegmentStore(WeightedForecastSegmentStore inner, int ttl, Clock clock) {
        return new CachedWeightedForecastSegmentStore(
                inner,
                Caches.<WeightedForecastSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedForecastSegment> findWeightedForecastSegments(WeightedForecastSegmentStore store, WeightedForecastSegmentQuery query) {
        return query.apply(store.list());
    }
}
