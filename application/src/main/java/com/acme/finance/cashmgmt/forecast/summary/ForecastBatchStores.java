package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastBatchStores {
    private ForecastBatchStores() {}

    public static ForecastBatchStore newMemoryForecastBatchStore() {
        return new MemoryForecastBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastBatchStore newCachedForecastBatchStore(ForecastBatchStore inner, int ttl, Clock clock) {
        return new CachedForecastBatchStore(inner, Caches.<ForecastBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ForecastBatch> findForecastBatches(ForecastBatchStore store, ForecastBatchQuery query) {
        return query.apply(store.list());
    }
}
