package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationVarianceStores {
    private AttestationVarianceStores() {}

    public static AttestationVarianceStore newMemoryAttestationVarianceStore() {
        return new MemoryAttestationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationVarianceStore newCachedAttestationVarianceStore(AttestationVarianceStore inner, int ttl, Clock clock) {
        return new CachedAttestationVarianceStore(
                inner,
                Caches.<AttestationVariance>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AttestationVariance> findAttestationVariances(AttestationVarianceStore store, AttestationVarianceQuery query) {
        return query.apply(store.list());
    }
}
