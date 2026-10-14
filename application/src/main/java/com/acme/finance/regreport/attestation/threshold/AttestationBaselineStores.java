package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationBaselineStores {
    private AttestationBaselineStores() {}

    public static AttestationBaselineStore newMemoryAttestationBaselineStore() {
        return new MemoryAttestationBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationBaselineStore newCachedAttestationBaselineStore(AttestationBaselineStore inner, int ttl, Clock clock) {
        return new CachedAttestationBaselineStore(
                inner,
                Caches.<AttestationBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AttestationBaseline> findAttestationBaselines(AttestationBaselineStore store, AttestationBaselineQuery query) {
        return query.apply(store.list());
    }
}
