package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastEstimateStores {
    private ForecastEstimateStores() {}

    public static ForecastEstimateStore newMemoryForecastEstimateStore() {
        return new MemoryForecastEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastEstimateStore newCachedForecastEstimateStore(ForecastEstimateStore inner, int ttl, Clock clock) {
        return new CachedForecastEstimateStore(inner, Caches.<ForecastEstimate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ForecastEstimate> findForecastEstimates(ForecastEstimateStore store, ForecastEstimateQuery query) {
        return query.apply(store.list());
    }
}
