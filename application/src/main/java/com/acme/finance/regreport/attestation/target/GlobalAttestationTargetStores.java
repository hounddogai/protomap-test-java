package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalAttestationTargetStores {
    private GlobalAttestationTargetStores() {}

    public static GlobalAttestationTargetStore newMemoryGlobalAttestationTargetStore() {
        return new MemoryGlobalAttestationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalAttestationTargetStore newCachedGlobalAttestationTargetStore(GlobalAttestationTargetStore inner, int ttl, Clock clock) {
        return new CachedGlobalAttestationTargetStore(
                inner,
                Caches.<GlobalAttestationTarget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalAttestationTarget> findGlobalAttestationTargets(GlobalAttestationTargetStore store, GlobalAttestationTargetQuery query) {
        return query.apply(store.list());
    }
}
