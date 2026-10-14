package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryAttestationTargetStores {
    private PrimaryAttestationTargetStores() {}

    public static PrimaryAttestationTargetStore newMemoryPrimaryAttestationTargetStore() {
        return new MemoryPrimaryAttestationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryAttestationTargetStore newCachedPrimaryAttestationTargetStore(PrimaryAttestationTargetStore inner, int ttl, Clock clock) {
        return new CachedPrimaryAttestationTargetStore(
                inner,
                Caches.<PrimaryAttestationTarget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryAttestationTarget> findPrimaryAttestationTargets(PrimaryAttestationTargetStore store, PrimaryAttestationTargetQuery query) {
        return query.apply(store.list());
    }
}
