package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationBatchStores {
    private AttestationBatchStores() {}

    public static AttestationBatchStore newMemoryAttestationBatchStore() {
        return new MemoryAttestationBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationBatchStore newCachedAttestationBatchStore(AttestationBatchStore inner, int ttl, Clock clock) {
        return new CachedAttestationBatchStore(inner, Caches.<AttestationBatch>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AttestationBatch> findAttestationBatches(AttestationBatchStore store, AttestationBatchQuery query) {
        return query.apply(store.list());
    }
}
