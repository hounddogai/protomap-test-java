package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledRightOfUseAllocationStores {
    private ScheduledRightOfUseAllocationStores() {}

    public static ScheduledRightOfUseAllocationStore newMemoryScheduledRightOfUseAllocationStore() {
        return new MemoryScheduledRightOfUseAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledRightOfUseAllocationStore newCachedScheduledRightOfUseAllocationStore(ScheduledRightOfUseAllocationStore inner, int ttl, Clock clock) {
        return new CachedScheduledRightOfUseAllocationStore(
                inner,
                Caches.<ScheduledRightOfUseAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledRightOfUseAllocation> findScheduledRightOfUseAllocations(ScheduledRightOfUseAllocationStore store, ScheduledRightOfUseAllocationQuery query) {
        return query.apply(store.list());
    }
}
