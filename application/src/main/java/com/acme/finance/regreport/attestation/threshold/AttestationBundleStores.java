package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationBundleStores {
    private AttestationBundleStores() {}

    public static AttestationBundleStore newMemoryAttestationBundleStore() {
        return new MemoryAttestationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationBundleStore newCachedAttestationBundleStore(AttestationBundleStore inner, int ttl, Clock clock) {
        return new CachedAttestationBundleStore(inner, Caches.<AttestationBundle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AttestationBundle> findAttestationBundles(AttestationBundleStore store, AttestationBundleQuery query) {
        return query.apply(store.list());
    }
}
