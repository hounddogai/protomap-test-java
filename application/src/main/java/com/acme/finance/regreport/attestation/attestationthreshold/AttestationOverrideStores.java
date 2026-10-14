package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationOverrideStores {
    private AttestationOverrideStores() {}

    public static AttestationOverrideStore newMemoryAttestationOverrideStore() {
        return new MemoryAttestationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationOverrideStore newCachedAttestationOverrideStore(AttestationOverrideStore inner, int ttl, Clock clock) {
        return new CachedAttestationOverrideStore(
                inner,
                Caches.<AttestationOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AttestationOverride> findAttestationOverrides(AttestationOverrideStore store, AttestationOverrideQuery query) {
        return query.apply(store.list());
    }
}
