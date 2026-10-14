package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedAttestationTargetStores {
    private BatchedAttestationTargetStores() {}

    public static BatchedAttestationTargetStore newMemoryBatchedAttestationTargetStore() {
        return new MemoryBatchedAttestationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedAttestationTargetStore newCachedBatchedAttestationTargetStore(BatchedAttestationTargetStore inner, int ttl, Clock clock) {
        return new CachedBatchedAttestationTargetStore(
                inner,
                Caches.<BatchedAttestationTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedAttestationTarget> findBatchedAttestationTargets(BatchedAttestationTargetStore store, BatchedAttestationTargetQuery query) {
        return query.apply(store.list());
    }
}
