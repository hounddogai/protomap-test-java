package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleAllocationStores {
    private ScheduleAllocationStores() {}

    public static ScheduleAllocationStore newMemoryScheduleAllocationStore() {
        return new MemoryScheduleAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleAllocationStore newCachedScheduleAllocationStore(ScheduleAllocationStore inner, int ttl, Clock clock) {
        return new CachedScheduleAllocationStore(inner, Caches.<ScheduleAllocation>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScheduleAllocation> findScheduleAllocations(ScheduleAllocationStore store, ScheduleAllocationQuery query) {
        return query.apply(store.list());
    }
}
