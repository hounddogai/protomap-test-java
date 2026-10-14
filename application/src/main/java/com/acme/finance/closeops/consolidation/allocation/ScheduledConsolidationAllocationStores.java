package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledConsolidationAllocationStores {
    private ScheduledConsolidationAllocationStores() {}

    public static ScheduledConsolidationAllocationStore newMemoryScheduledConsolidationAllocationStore() {
        return new MemoryScheduledConsolidationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledConsolidationAllocationStore newCachedScheduledConsolidationAllocationStore(ScheduledConsolidationAllocationStore inner, int ttl, Clock clock) {
        return new CachedScheduledConsolidationAllocationStore(
                inner,
                Caches.<ScheduledConsolidationAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledConsolidationAllocation> findScheduledConsolidationAllocations(ScheduledConsolidationAllocationStore store, ScheduledConsolidationAllocationQuery query) {
        return query.apply(store.list());
    }
}
