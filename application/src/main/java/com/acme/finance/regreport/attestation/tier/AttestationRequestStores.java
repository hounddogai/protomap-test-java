package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationRequestStores {
    private AttestationRequestStores() {}

    public static AttestationRequestStore newMemoryAttestationRequestStore() {
        return new MemoryAttestationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationRequestStore newCachedAttestationRequestStore(AttestationRequestStore inner, int ttl, Clock clock) {
        return new CachedAttestationRequestStore(inner, Caches.<AttestationRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AttestationRequest> findAttestationRequests(AttestationRequestStore store, AttestationRequestQuery query) {
        return query.apply(store.list());
    }
}
