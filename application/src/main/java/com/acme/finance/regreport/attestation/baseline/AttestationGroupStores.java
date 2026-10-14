package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationGroupStores {
    private AttestationGroupStores() {}

    public static AttestationGroupStore newMemoryAttestationGroupStore() {
        return new MemoryAttestationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationGroupStore newCachedAttestationGroupStore(AttestationGroupStore inner, int ttl, Clock clock) {
        return new CachedAttestationGroupStore(inner, Caches.<AttestationGroup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AttestationGroup> findAttestationGroups(AttestationGroupStore store, AttestationGroupQuery query) {
        return query.apply(store.list());
    }
}
