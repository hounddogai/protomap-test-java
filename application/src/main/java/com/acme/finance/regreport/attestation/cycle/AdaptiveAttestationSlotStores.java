package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveAttestationSlotStores {
    private AdaptiveAttestationSlotStores() {}

    public static AdaptiveAttestationSlotStore newMemoryAdaptiveAttestationSlotStore() {
        return new MemoryAdaptiveAttestationSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveAttestationSlotStore newCachedAdaptiveAttestationSlotStore(AdaptiveAttestationSlotStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveAttestationSlotStore(
                inner,
                Caches.<AdaptiveAttestationSlot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveAttestationSlot> findAdaptiveAttestationSlots(AdaptiveAttestationSlotStore store, AdaptiveAttestationSlotQuery query) {
        return query.apply(store.list());
    }
}
