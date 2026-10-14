package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseAllocationStores {
    private LeaseAllocationStores() {}

    public static LeaseAllocationStore newMemoryLeaseAllocationStore() {
        return new MemoryLeaseAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseAllocationStore newCachedLeaseAllocationStore(LeaseAllocationStore inner, int ttl, Clock clock) {
        return new CachedLeaseAllocationStore(inner, Caches.<LeaseAllocation>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LeaseAllocation> findLeaseAllocations(LeaseAllocationStore store, LeaseAllocationQuery query) {
        return query.apply(store.list());
    }
}
