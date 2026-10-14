package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedContractForecastStores {
    private BatchedContractForecastStores() {}

    public static BatchedContractForecastStore newMemoryBatchedContractForecastStore() {
        return new MemoryBatchedContractForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedContractForecastStore newCachedBatchedContractForecastStore(BatchedContractForecastStore inner, int ttl, Clock clock) {
        return new CachedBatchedContractForecastStore(
                inner,
                Caches.<BatchedContractForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedContractForecast> findBatchedContractForecasts(BatchedContractForecastStore store, BatchedContractForecastQuery query) {
        return query.apply(store.list());
    }
}
