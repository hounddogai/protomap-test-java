package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalAllocationWindowStores {
    private GlobalAllocationWindowStores() {}

    public static GlobalAllocationWindowStore newMemoryGlobalAllocationWindowStore() {
        return new MemoryGlobalAllocationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalAllocationWindowStore newCachedGlobalAllocationWindowStore(GlobalAllocationWindowStore inner, int ttl, Clock clock) {
        return new CachedGlobalAllocationWindowStore(
                inner,
                Caches.<GlobalAllocationWindow>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalAllocationWindow> findGlobalAllocationWindows(GlobalAllocationWindowStore store, GlobalAllocationWindowQuery query) {
        return query.apply(store.list());
    }
}
