package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationTargetStores {
    private AttestationTargetStores() {}

    public static AttestationTargetStore newMemoryAttestationTargetStore() {
        return new MemoryAttestationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationTargetStore newCachedAttestationTargetStore(AttestationTargetStore inner, int ttl, Clock clock) {
        return new CachedAttestationTargetStore(inner, Caches.<AttestationTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AttestationTarget> findAttestationTargets(AttestationTargetStore store, AttestationTargetQuery query) {
        return query.apply(store.list());
    }
}
