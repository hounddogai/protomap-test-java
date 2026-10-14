package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientLeaseSlotStores {
    private LenientLeaseSlotStores() {}

    public static LenientLeaseSlotStore newMemoryLenientLeaseSlotStore() {
        return new MemoryLenientLeaseSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientLeaseSlotStore newCachedLenientLeaseSlotStore(LenientLeaseSlotStore inner, int ttl, Clock clock) {
        return new CachedLenientLeaseSlotStore(inner, Caches.<LenientLeaseSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LenientLeaseSlot> findLenientLeaseSlots(LenientLeaseSlotStore store, LenientLeaseSlotQuery query) {
        return query.apply(store.list());
    }
}
