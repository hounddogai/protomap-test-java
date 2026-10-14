package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveForecastBatchStores {
    private AdaptiveForecastBatchStores() {}

    public static AdaptiveForecastBatchStore newMemoryAdaptiveForecastBatchStore() {
        return new MemoryAdaptiveForecastBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveForecastBatchStore newCachedAdaptiveForecastBatchStore(AdaptiveForecastBatchStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveForecastBatchStore(
                inner,
                Caches.<AdaptiveForecastBatch>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveForecastBatch> findAdaptiveForecastBatches(AdaptiveForecastBatchStore store, AdaptiveForecastBatchQuery query) {
        return query.apply(store.list());
    }
}
