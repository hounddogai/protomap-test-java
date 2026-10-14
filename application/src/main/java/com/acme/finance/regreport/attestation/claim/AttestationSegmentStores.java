package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationSegmentStores {
    private AttestationSegmentStores() {}

    public static AttestationSegmentStore newMemoryAttestationSegmentStore() {
        return new MemoryAttestationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationSegmentStore newCachedAttestationSegmentStore(AttestationSegmentStore inner, int ttl, Clock clock) {
        return new CachedAttestationSegmentStore(inner, Caches.<AttestationSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AttestationSegment> findAttestationSegments(AttestationSegmentStore store, AttestationSegmentQuery query) {
        return query.apply(store.list());
    }
}
