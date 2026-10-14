package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackAttestationThresholdStores {
    private FallbackAttestationThresholdStores() {}

    public static FallbackAttestationThresholdStore newMemoryFallbackAttestationThresholdStore() {
        return new MemoryFallbackAttestationThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackAttestationThresholdStore newCachedFallbackAttestationThresholdStore(FallbackAttestationThresholdStore inner, int ttl, Clock clock) {
        return new CachedFallbackAttestationThresholdStore(
                inner,
                Caches.<FallbackAttestationThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackAttestationThreshold> findFallbackAttestationThresholds(FallbackAttestationThresholdStore store, FallbackAttestationThresholdQuery query) {
        return query.apply(store.list());
    }
}
