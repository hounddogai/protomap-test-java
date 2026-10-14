package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAttestationRequestStores {
    private StrictAttestationRequestStores() {}

    public static StrictAttestationRequestStore newMemoryStrictAttestationRequestStore() {
        return new MemoryStrictAttestationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAttestationRequestStore newCachedStrictAttestationRequestStore(StrictAttestationRequestStore inner, int ttl, Clock clock) {
        return new CachedStrictAttestationRequestStore(
                inner,
                Caches.<StrictAttestationRequest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictAttestationRequest> findStrictAttestationRequests(StrictAttestationRequestStore store, StrictAttestationRequestQuery query) {
        return query.apply(store.list());
    }
}
