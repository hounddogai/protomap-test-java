package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAttestationClaimStores {
    private LegacyAttestationClaimStores() {}

    public static LegacyAttestationClaimStore newMemoryLegacyAttestationClaimStore() {
        return new MemoryLegacyAttestationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAttestationClaimStore newCachedLegacyAttestationClaimStore(LegacyAttestationClaimStore inner, int ttl, Clock clock) {
        return new CachedLegacyAttestationClaimStore(
                inner,
                Caches.<LegacyAttestationClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAttestationClaim> findLegacyAttestationClaims(LegacyAttestationClaimStore store, LegacyAttestationClaimQuery query) {
        return query.apply(store.list());
    }
}
