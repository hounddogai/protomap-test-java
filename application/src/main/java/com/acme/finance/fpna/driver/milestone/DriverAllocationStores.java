package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverAllocationStores {
    private DriverAllocationStores() {}

    public static DriverAllocationStore newMemoryDriverAllocationStore() {
        return new MemoryDriverAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverAllocationStore newCachedDriverAllocationStore(DriverAllocationStore inner, int ttl, Clock clock) {
        return new CachedDriverAllocationStore(inner, Caches.<DriverAllocation>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DriverAllocation> findDriverAllocations(DriverAllocationStore store, DriverAllocationQuery query) {
        return query.apply(store.list());
    }
}
