package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseSlotStores {
    private PeriodCloseSlotStores() {}

    public static PeriodCloseSlotStore newMemoryPeriodCloseSlotStore() {
        return new MemoryPeriodCloseSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseSlotStore newCachedPeriodCloseSlotStore(PeriodCloseSlotStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseSlotStore(inner, Caches.<PeriodCloseSlot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseSlot> findPeriodCloseSlots(PeriodCloseSlotStore store, PeriodCloseSlotQuery query) {
        return query.apply(store.list());
    }
}
