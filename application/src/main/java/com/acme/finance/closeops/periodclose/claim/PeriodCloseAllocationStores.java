package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseAllocationStores {
    private PeriodCloseAllocationStores() {}

    public static PeriodCloseAllocationStore newMemoryPeriodCloseAllocationStore() {
        return new MemoryPeriodCloseAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseAllocationStore newCachedPeriodCloseAllocationStore(PeriodCloseAllocationStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseAllocationStore(
                inner,
                Caches.<PeriodCloseAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PeriodCloseAllocation> findPeriodCloseAllocations(PeriodCloseAllocationStore store, PeriodCloseAllocationQuery query) {
        return query.apply(store.list());
    }
}
