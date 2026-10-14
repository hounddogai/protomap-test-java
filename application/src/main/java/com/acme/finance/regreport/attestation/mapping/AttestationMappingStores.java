package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationMappingStores {
    private AttestationMappingStores() {}

    public static AttestationMappingStore newMemoryAttestationMappingStore() {
        return new MemoryAttestationMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationMappingStore newCachedAttestationMappingStore(AttestationMappingStore inner, int ttl, Clock clock) {
        return new CachedAttestationMappingStore(inner, Caches.<AttestationMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AttestationMapping> findAttestationMappings(AttestationMappingStore store, AttestationMappingQuery query) {
        return query.apply(store.list());
    }
}
