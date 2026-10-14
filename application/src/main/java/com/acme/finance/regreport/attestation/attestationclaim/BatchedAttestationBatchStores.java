package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedAttestationBatchStores {
    private BatchedAttestationBatchStores() {}

    public static BatchedAttestationBatchStore newMemoryBatchedAttestationBatchStore() {
        return new MemoryBatchedAttestationBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedAttestationBatchStore newCachedBatchedAttestationBatchStore(BatchedAttestationBatchStore inner, int ttl, Clock clock) {
        return new CachedBatchedAttestationBatchStore(
                inner,
                Caches.<BatchedAttestationBatch>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedAttestationBatch> findBatchedAttestationBatches(BatchedAttestationBatchStore store, BatchedAttestationBatchQuery query) {
        return query.apply(store.list());
    }
}
