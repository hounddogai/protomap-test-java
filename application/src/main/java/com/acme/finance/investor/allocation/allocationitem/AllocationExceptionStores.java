package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationExceptionStores {
    private AllocationExceptionStores() {}

    public static AllocationExceptionStore newMemoryAllocationExceptionStore() {
        return new MemoryAllocationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationExceptionStore newCachedAllocationExceptionStore(AllocationExceptionStore inner, int ttl, Clock clock) {
        return new CachedAllocationExceptionStore(
                inner,
                Caches.<AllocationException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AllocationException> findAllocationExceptions(AllocationExceptionStore store, AllocationExceptionQuery query) {
        return query.apply(store.list());
    }
}
