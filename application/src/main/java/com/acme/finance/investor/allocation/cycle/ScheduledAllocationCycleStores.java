package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledAllocationCycleStores {
    private ScheduledAllocationCycleStores() {}

    public static ScheduledAllocationCycleStore newMemoryScheduledAllocationCycleStore() {
        return new MemoryScheduledAllocationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledAllocationCycleStore newCachedScheduledAllocationCycleStore(ScheduledAllocationCycleStore inner, int ttl, Clock clock) {
        return new CachedScheduledAllocationCycleStore(
                inner,
                Caches.<ScheduledAllocationCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledAllocationCycle> findScheduledAllocationCycles(ScheduledAllocationCycleStore store, ScheduledAllocationCycleQuery query) {
        return query.apply(store.list());
    }
}
