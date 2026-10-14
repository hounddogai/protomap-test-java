package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantAllocationStores {
    private CovenantAllocationStores() {}

    public static CovenantAllocationStore newMemoryCovenantAllocationStore() {
        return new MemoryCovenantAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantAllocationStore newCachedCovenantAllocationStore(CovenantAllocationStore inner, int ttl, Clock clock) {
        return new CachedCovenantAllocationStore(inner, Caches.<CovenantAllocation>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CovenantAllocation> findCovenantAllocations(CovenantAllocationStore store, CovenantAllocationQuery query) {
        return query.apply(store.list());
    }
}
