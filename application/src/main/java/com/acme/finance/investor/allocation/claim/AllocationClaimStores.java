package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationClaimStores {
    private AllocationClaimStores() {}

    public static AllocationClaimStore newMemoryAllocationClaimStore() {
        return new MemoryAllocationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationClaimStore newCachedAllocationClaimStore(AllocationClaimStore inner, int ttl, Clock clock) {
        return new CachedAllocationClaimStore(inner, Caches.<AllocationClaim>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AllocationClaim> findAllocationClaims(AllocationClaimStore store, AllocationClaimQuery query) {
        return query.apply(store.list());
    }
}
