package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAttestationThresholdStores {
    private CappedAttestationThresholdStores() {}

    public static CappedAttestationThresholdStore newMemoryCappedAttestationThresholdStore() {
        return new MemoryCappedAttestationThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAttestationThresholdStore newCachedCappedAttestationThresholdStore(CappedAttestationThresholdStore inner, int ttl, Clock clock) {
        return new CachedCappedAttestationThresholdStore(
                inner,
                Caches.<CappedAttestationThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedAttestationThreshold> findCappedAttestationThresholds(CappedAttestationThresholdStore store, CappedAttestationThresholdQuery query) {
        return query.apply(store.list());
    }
}
