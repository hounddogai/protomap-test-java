package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallAllocationStores {
    private CapitalCallAllocationStores() {}

    public static CapitalCallAllocationStore newMemoryCapitalCallAllocationStore() {
        return new MemoryCapitalCallAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallAllocationStore newCachedCapitalCallAllocationStore(CapitalCallAllocationStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallAllocationStore(
                inner,
                Caches.<CapitalCallAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallAllocation> findCapitalCallAllocations(CapitalCallAllocationStore store, CapitalCallAllocationQuery query) {
        return query.apply(store.list());
    }
}
