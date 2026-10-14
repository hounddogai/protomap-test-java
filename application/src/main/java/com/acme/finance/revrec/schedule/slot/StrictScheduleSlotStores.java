package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictScheduleSlotStores {
    private StrictScheduleSlotStores() {}

    public static StrictScheduleSlotStore newMemoryStrictScheduleSlotStore() {
        return new MemoryStrictScheduleSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictScheduleSlotStore newCachedStrictScheduleSlotStore(StrictScheduleSlotStore inner, int ttl, Clock clock) {
        return new CachedStrictScheduleSlotStore(inner, Caches.<StrictScheduleSlot>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<StrictScheduleSlot> findStrictScheduleSlots(StrictScheduleSlotStore store, StrictScheduleSlotQuery query) {
        return query.apply(store.list());
    }
}
