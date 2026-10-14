package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationBundleStores {
    private AllocationBundleStores() {}

    public static AllocationBundleStore newMemoryAllocationBundleStore() {
        return new MemoryAllocationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationBundleStore newCachedAllocationBundleStore(AllocationBundleStore inner, int ttl, Clock clock) {
        return new CachedAllocationBundleStore(inner, Caches.<AllocationBundle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationBundle> findAllocationBundles(AllocationBundleStore store, AllocationBundleQuery query) {
        return query.apply(store.list());
    }
}
