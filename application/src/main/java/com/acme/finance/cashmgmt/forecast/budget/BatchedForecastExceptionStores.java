package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedForecastExceptionStores {
    private BatchedForecastExceptionStores() {}

    public static BatchedForecastExceptionStore newMemoryBatchedForecastExceptionStore() {
        return new MemoryBatchedForecastExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedForecastExceptionStore newCachedBatchedForecastExceptionStore(BatchedForecastExceptionStore inner, int ttl, Clock clock) {
        return new CachedBatchedForecastExceptionStore(
                inner,
                Caches.<BatchedForecastException>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedForecastException> findBatchedForecastExceptions(BatchedForecastExceptionStore store, BatchedForecastExceptionQuery query) {
        return query.apply(store.list());
    }
}
