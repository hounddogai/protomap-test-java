package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationRequestStores {
    private AllocationRequestStores() {}

    public static AllocationRequestStore newMemoryAllocationRequestStore() {
        return new MemoryAllocationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationRequestStore newCachedAllocationRequestStore(AllocationRequestStore inner, int ttl, Clock clock) {
        return new CachedAllocationRequestStore(inner, Caches.<AllocationRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AllocationRequest> findAllocationRequests(AllocationRequestStore store, AllocationRequestQuery query) {
        return query.apply(store.list());
    }
}
