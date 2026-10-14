package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationAllocationStores {
    private AttestationAllocationStores() {}

    public static AttestationAllocationStore newMemoryAttestationAllocationStore() {
        return new MemoryAttestationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationAllocationStore newCachedAttestationAllocationStore(AttestationAllocationStore inner, int ttl, Clock clock) {
        return new CachedAttestationAllocationStore(
                inner,
                Caches.<AttestationAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AttestationAllocation> findAttestationAllocations(AttestationAllocationStore store, AttestationAllocationQuery query) {
        return query.apply(store.list());
    }
}
