package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedForecastAgreementStores {
    private BatchedForecastAgreementStores() {}

    public static BatchedForecastAgreementStore newMemoryBatchedForecastAgreementStore() {
        return new MemoryBatchedForecastAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedForecastAgreementStore newCachedBatchedForecastAgreementStore(BatchedForecastAgreementStore inner, int ttl, Clock clock) {
        return new CachedBatchedForecastAgreementStore(
                inner,
                Caches.<BatchedForecastAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedForecastAgreement> findBatchedForecastAgreements(BatchedForecastAgreementStore store, BatchedForecastAgreementQuery query) {
        return query.apply(store.list());
    }
}
