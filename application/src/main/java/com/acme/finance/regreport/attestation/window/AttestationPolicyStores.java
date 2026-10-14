package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationPolicyStores {
    private AttestationPolicyStores() {}

    public static AttestationPolicyStore newMemoryAttestationPolicyStore() {
        return new MemoryAttestationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationPolicyStore newCachedAttestationPolicyStore(AttestationPolicyStore inner, int ttl, Clock clock) {
        return new CachedAttestationPolicyStore(inner, Caches.<AttestationPolicy>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AttestationPolicy> findAttestationPolicies(AttestationPolicyStore store, AttestationPolicyQuery query) {
        return query.apply(store.list());
    }
}
