package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusSlotStores {
    private NexusSlotStores() {}

    public static NexusSlotStore newMemoryNexusSlotStore() {
        return new MemoryNexusSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusSlotStore newCachedNexusSlotStore(NexusSlotStore inner, int ttl, Clock clock) {
        return new CachedNexusSlotStore(inner, Caches.<NexusSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NexusSlot> findNexusSlots(NexusSlotStore store, NexusSlotQuery query) {
        return query.apply(store.list());
    }
}
