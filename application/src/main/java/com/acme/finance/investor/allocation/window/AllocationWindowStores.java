package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationWindowStores {
    private AllocationWindowStores() {}

    public static AllocationWindowStore newMemoryAllocationWindowStore() {
        return new MemoryAllocationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationWindowStore newCachedAllocationWindowStore(AllocationWindowStore inner, int ttl, Clock clock) {
        return new CachedAllocationWindowStore(inner, Caches.<AllocationWindow>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AllocationWindow> findAllocationWindows(AllocationWindowStore store, AllocationWindowQuery query) {
        return query.apply(store.list());
    }
}
