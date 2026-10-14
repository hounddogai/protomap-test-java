package com.acme.finance.closeops.accrual.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualAllocationStores {
    private AccrualAllocationStores() {}

    public static AccrualAllocationStore newMemoryAccrualAllocationStore() {
        return new MemoryAccrualAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualAllocationStore newCachedAccrualAllocationStore(AccrualAllocationStore inner, int ttl, Clock clock) {
        return new CachedAccrualAllocationStore(inner, Caches.<AccrualAllocation>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AccrualAllocation> findAccrualAllocations(AccrualAllocationStore store, AccrualAllocationQuery query) {
        return query.apply(store.list());
    }
}
