package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultSweepSlotStores {
    private DefaultSweepSlotStores() {}

    public static DefaultSweepSlotStore newMemoryDefaultSweepSlotStore() {
        return new MemoryDefaultSweepSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultSweepSlotStore newCachedDefaultSweepSlotStore(DefaultSweepSlotStore inner, int ttl, Clock clock) {
        return new CachedDefaultSweepSlotStore(inner, Caches.<DefaultSweepSlot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DefaultSweepSlot> findDefaultSweepSlots(DefaultSweepSlotStore store, DefaultSweepSlotQuery query) {
        return query.apply(store.list());
    }
}
