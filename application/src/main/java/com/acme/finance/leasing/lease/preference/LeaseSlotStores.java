package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseSlotStores {
    private LeaseSlotStores() {}

    public static LeaseSlotStore newMemoryLeaseSlotStore() {
        return new MemoryLeaseSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseSlotStore newCachedLeaseSlotStore(LeaseSlotStore inner, int ttl, Clock clock) {
        return new CachedLeaseSlotStore(inner, Caches.<LeaseSlot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LeaseSlot> findLeaseSlots(LeaseSlotStore store, LeaseSlotQuery query) {
        return query.apply(store.list());
    }
}
