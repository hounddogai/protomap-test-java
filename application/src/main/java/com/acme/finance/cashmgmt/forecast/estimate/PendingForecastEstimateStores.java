package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingForecastEstimateStores {
    private PendingForecastEstimateStores() {}

    public static PendingForecastEstimateStore newMemoryPendingForecastEstimateStore() {
        return new MemoryPendingForecastEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingForecastEstimateStore newCachedPendingForecastEstimateStore(PendingForecastEstimateStore inner, int ttl, Clock clock) {
        return new CachedPendingForecastEstimateStore(
                inner,
                Caches.<PendingForecastEstimate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingForecastEstimate> findPendingForecastEstimates(PendingForecastEstimateStore store, PendingForecastEstimateQuery query) {
        return query.apply(store.list());
    }
}
