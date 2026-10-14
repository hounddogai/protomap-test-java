package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSweepSlotStores {
    private GlobalSweepSlotStores() {}

    public static GlobalSweepSlotStore newMemoryGlobalSweepSlotStore() {
        return new MemoryGlobalSweepSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSweepSlotStore newCachedGlobalSweepSlotStore(GlobalSweepSlotStore inner, int ttl, Clock clock) {
        return new CachedGlobalSweepSlotStore(inner, Caches.<GlobalSweepSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<GlobalSweepSlot> findGlobalSweepSlots(GlobalSweepSlotStore store, GlobalSweepSlotQuery query) {
        return query.apply(store.list());
    }
}
