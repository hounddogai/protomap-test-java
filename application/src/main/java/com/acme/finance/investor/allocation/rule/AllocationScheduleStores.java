package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationScheduleStores {
    private AllocationScheduleStores() {}

    public static AllocationScheduleStore newMemoryAllocationScheduleStore() {
        return new MemoryAllocationScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationScheduleStore newCachedAllocationScheduleStore(AllocationScheduleStore inner, int ttl, Clock clock) {
        return new CachedAllocationScheduleStore(inner, Caches.<AllocationSchedule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AllocationSchedule> findAllocationSchedules(AllocationScheduleStore store, AllocationScheduleQuery query) {
        return query.apply(store.list());
    }
}
