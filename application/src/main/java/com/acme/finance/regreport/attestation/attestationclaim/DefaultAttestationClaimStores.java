package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultAttestationClaimStores {
    private DefaultAttestationClaimStores() {}

    public static DefaultAttestationClaimStore newMemoryDefaultAttestationClaimStore() {
        return new MemoryDefaultAttestationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultAttestationClaimStore newCachedDefaultAttestationClaimStore(DefaultAttestationClaimStore inner, int ttl, Clock clock) {
        return new CachedDefaultAttestationClaimStore(
                inner,
                Caches.<DefaultAttestationClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultAttestationClaim> findDefaultAttestationClaims(DefaultAttestationClaimStore store, DefaultAttestationClaimQuery query) {
        return query.apply(store.list());
    }
}
