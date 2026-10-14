package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationManifestStores {
    private AttestationManifestStores() {}

    public static AttestationManifestStore newMemoryAttestationManifestStore() {
        return new MemoryAttestationManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationManifestStore newCachedAttestationManifestStore(AttestationManifestStore inner, int ttl, Clock clock) {
        return new CachedAttestationManifestStore(
                inner,
                Caches.<AttestationManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AttestationManifest> findAttestationManifests(AttestationManifestStore store, AttestationManifestQuery query) {
        return query.apply(store.list());
    }
}
