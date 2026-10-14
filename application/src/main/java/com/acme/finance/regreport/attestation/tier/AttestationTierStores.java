package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationTierStores {
    private AttestationTierStores() {}

    public static AttestationTierStore newMemoryAttestationTierStore() {
        return new MemoryAttestationTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationTierStore newCachedAttestationTierStore(AttestationTierStore inner, int ttl, Clock clock) {
        return new CachedAttestationTierStore(inner, Caches.<AttestationTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AttestationTier> findAttestationTiers(AttestationTierStore store, AttestationTierQuery query) {
        return query.apply(store.list());
    }
}
