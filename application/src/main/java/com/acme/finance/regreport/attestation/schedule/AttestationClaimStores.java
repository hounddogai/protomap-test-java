package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationClaimStores {
    private AttestationClaimStores() {}

    public static AttestationClaimStore newMemoryAttestationClaimStore() {
        return new MemoryAttestationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationClaimStore newCachedAttestationClaimStore(AttestationClaimStore inner, int ttl, Clock clock) {
        return new CachedAttestationClaimStore(inner, Caches.<AttestationClaim>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AttestationClaim> findAttestationClaims(AttestationClaimStore store, AttestationClaimQuery query) {
        return query.apply(store.list());
    }
}
