package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveAttestationDigestStores {
    private AdaptiveAttestationDigestStores() {}

    public static AdaptiveAttestationDigestStore newMemoryAdaptiveAttestationDigestStore() {
        return new MemoryAdaptiveAttestationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveAttestationDigestStore newCachedAdaptiveAttestationDigestStore(AdaptiveAttestationDigestStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveAttestationDigestStore(
                inner,
                Caches.<AdaptiveAttestationDigest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveAttestationDigest> findAdaptiveAttestationDigests(AdaptiveAttestationDigestStore store, AdaptiveAttestationDigestQuery query) {
        return query.apply(store.list());
    }
}
