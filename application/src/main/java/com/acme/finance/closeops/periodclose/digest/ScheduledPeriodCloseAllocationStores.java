package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPeriodCloseAllocationStores {
    private ScheduledPeriodCloseAllocationStores() {}

    public static ScheduledPeriodCloseAllocationStore newMemoryScheduledPeriodCloseAllocationStore() {
        return new MemoryScheduledPeriodCloseAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPeriodCloseAllocationStore newCachedScheduledPeriodCloseAllocationStore(ScheduledPeriodCloseAllocationStore inner, int ttl, Clock clock) {
        return new CachedScheduledPeriodCloseAllocationStore(
                inner,
                Caches.<ScheduledPeriodCloseAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPeriodCloseAllocation> findScheduledPeriodCloseAllocations(ScheduledPeriodCloseAllocationStore store, ScheduledPeriodCloseAllocationQuery query) {
        return query.apply(store.list());
    }
}
