package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastAdjustmentStores {
    private ForecastAdjustmentStores() {}

    public static ForecastAdjustmentStore newMemoryForecastAdjustmentStore() {
        return new MemoryForecastAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastAdjustmentStore newCachedForecastAdjustmentStore(ForecastAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedForecastAdjustmentStore(inner, Caches.<ForecastAdjustment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastAdjustment> findForecastAdjustments(ForecastAdjustmentStore store, ForecastAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
