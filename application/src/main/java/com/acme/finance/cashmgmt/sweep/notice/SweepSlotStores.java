package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepSlotStores {
    private SweepSlotStores() {}

    public static SweepSlotStore newMemorySweepSlotStore() {
        return new MemorySweepSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepSlotStore newCachedSweepSlotStore(SweepSlotStore inner, int ttl, Clock clock) {
        return new CachedSweepSlotStore(inner, Caches.<SweepSlot>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SweepSlot> findSweepSlots(SweepSlotStore store, SweepSlotQuery query) {
        return query.apply(store.list());
    }
}
