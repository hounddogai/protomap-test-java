package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAttestationBaselineStores {
    private StrictAttestationBaselineStores() {}

    public static StrictAttestationBaselineStore newMemoryStrictAttestationBaselineStore() {
        return new MemoryStrictAttestationBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAttestationBaselineStore newCachedStrictAttestationBaselineStore(StrictAttestationBaselineStore inner, int ttl, Clock clock) {
        return new CachedStrictAttestationBaselineStore(
                inner,
                Caches.<StrictAttestationBaseline>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictAttestationBaseline> findStrictAttestationBaselines(StrictAttestationBaselineStore store, StrictAttestationBaselineQuery query) {
        return query.apply(store.list());
    }
}
