package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedAttestationMetricStores {
    private BatchedAttestationMetricStores() {}

    public static BatchedAttestationMetricStore newMemoryBatchedAttestationMetricStore() {
        return new MemoryBatchedAttestationMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedAttestationMetricStore newCachedBatchedAttestationMetricStore(BatchedAttestationMetricStore inner, int ttl, Clock clock) {
        return new CachedBatchedAttestationMetricStore(
                inner,
                Caches.<BatchedAttestationMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedAttestationMetric> findBatchedAttestationMetrics(BatchedAttestationMetricStore store, BatchedAttestationMetricQuery query) {
        return query.apply(store.list());
    }
}
