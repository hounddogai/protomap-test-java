package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveAttestationGroupStores {
    private AdaptiveAttestationGroupStores() {}

    public static AdaptiveAttestationGroupStore newMemoryAdaptiveAttestationGroupStore() {
        return new MemoryAdaptiveAttestationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveAttestationGroupStore newCachedAdaptiveAttestationGroupStore(AdaptiveAttestationGroupStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveAttestationGroupStore(
                inner,
                Caches.<AdaptiveAttestationGroup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveAttestationGroup> findAdaptiveAttestationGroups(AdaptiveAttestationGroupStore store, AdaptiveAttestationGroupQuery query) {
        return query.apply(store.list());
    }
}
