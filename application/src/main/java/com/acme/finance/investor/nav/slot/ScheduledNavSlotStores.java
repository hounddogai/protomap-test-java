package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledNavSlotStores {
    private ScheduledNavSlotStores() {}

    public static ScheduledNavSlotStore newMemoryScheduledNavSlotStore() {
        return new MemoryScheduledNavSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledNavSlotStore newCachedScheduledNavSlotStore(ScheduledNavSlotStore inner, int ttl, Clock clock) {
        return new CachedScheduledNavSlotStore(inner, Caches.<ScheduledNavSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScheduledNavSlot> findScheduledNavSlots(ScheduledNavSlotStore store, ScheduledNavSlotQuery query) {
        return query.apply(store.list());
    }
}
