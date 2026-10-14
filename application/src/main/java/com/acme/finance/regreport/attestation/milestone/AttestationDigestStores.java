package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationDigestStores {
    private AttestationDigestStores() {}

    public static AttestationDigestStore newMemoryAttestationDigestStore() {
        return new MemoryAttestationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationDigestStore newCachedAttestationDigestStore(AttestationDigestStore inner, int ttl, Clock clock) {
        return new CachedAttestationDigestStore(inner, Caches.<AttestationDigest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AttestationDigest> findAttestationDigests(AttestationDigestStore store, AttestationDigestQuery query) {
        return query.apply(store.list());
    }
}
