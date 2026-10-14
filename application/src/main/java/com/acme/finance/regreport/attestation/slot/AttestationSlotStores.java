package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationSlotStores {
    private AttestationSlotStores() {}

    public static AttestationSlotStore newMemoryAttestationSlotStore() {
        return new MemoryAttestationSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationSlotStore newCachedAttestationSlotStore(AttestationSlotStore inner, int ttl, Clock clock) {
        return new CachedAttestationSlotStore(inner, Caches.<AttestationSlot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AttestationSlot> findAttestationSlots(AttestationSlotStore store, AttestationSlotQuery query) {
        return query.apply(store.list());
    }
}
