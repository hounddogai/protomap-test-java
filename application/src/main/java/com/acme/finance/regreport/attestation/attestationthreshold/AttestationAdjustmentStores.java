package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationAdjustmentStores {
    private AttestationAdjustmentStores() {}

    public static AttestationAdjustmentStore newMemoryAttestationAdjustmentStore() {
        return new MemoryAttestationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationAdjustmentStore newCachedAttestationAdjustmentStore(AttestationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedAttestationAdjustmentStore(
                inner,
                Caches.<AttestationAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AttestationAdjustment> findAttestationAdjustments(AttestationAdjustmentStore store, AttestationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
