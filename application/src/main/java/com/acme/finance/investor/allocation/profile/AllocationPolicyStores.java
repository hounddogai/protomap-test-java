package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationPolicyStores {
    private AllocationPolicyStores() {}

    public static AllocationPolicyStore newMemoryAllocationPolicyStore() {
        return new MemoryAllocationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationPolicyStore newCachedAllocationPolicyStore(AllocationPolicyStore inner, int ttl, Clock clock) {
        return new CachedAllocationPolicyStore(inner, Caches.<AllocationPolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AllocationPolicy> findAllocationPolicies(AllocationPolicyStore store, AllocationPolicyQuery query) {
        return query.apply(store.list());
    }
}
