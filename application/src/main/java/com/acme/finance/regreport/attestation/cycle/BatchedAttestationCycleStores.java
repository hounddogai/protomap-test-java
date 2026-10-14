package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedAttestationCycleStores {
    private BatchedAttestationCycleStores() {}

    public static BatchedAttestationCycleStore newMemoryBatchedAttestationCycleStore() {
        return new MemoryBatchedAttestationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedAttestationCycleStore newCachedBatchedAttestationCycleStore(BatchedAttestationCycleStore inner, int ttl, Clock clock) {
        return new CachedBatchedAttestationCycleStore(
                inner,
                Caches.<BatchedAttestationCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedAttestationCycle> findBatchedAttestationCycles(BatchedAttestationCycleStore store, BatchedAttestationCycleQuery query) {
        return query.apply(store.list());
    }
}
