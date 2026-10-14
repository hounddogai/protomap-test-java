package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalAllocationStores {
    private RenewalAllocationStores() {}

    public static RenewalAllocationStore newMemoryRenewalAllocationStore() {
        return new MemoryRenewalAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalAllocationStore newCachedRenewalAllocationStore(RenewalAllocationStore inner, int ttl, Clock clock) {
        return new CachedRenewalAllocationStore(inner, Caches.<RenewalAllocation>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RenewalAllocation> findRenewalAllocations(RenewalAllocationStore store, RenewalAllocationQuery query) {
        return query.apply(store.list());
    }
}
