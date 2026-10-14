package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveAttestationPolicyStores {
    private AdaptiveAttestationPolicyStores() {}

    public static AdaptiveAttestationPolicyStore newMemoryAdaptiveAttestationPolicyStore() {
        return new MemoryAdaptiveAttestationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveAttestationPolicyStore newCachedAdaptiveAttestationPolicyStore(AdaptiveAttestationPolicyStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveAttestationPolicyStore(
                inner,
                Caches.<AdaptiveAttestationPolicy>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveAttestationPolicy> findAdaptiveAttestationPolicies(AdaptiveAttestationPolicyStore store, AdaptiveAttestationPolicyQuery query) {
        return query.apply(store.list());
    }
}
