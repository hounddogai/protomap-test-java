package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachAllocationStores {
    private PolicyBreachAllocationStores() {}

    public static PolicyBreachAllocationStore newMemoryPolicyBreachAllocationStore() {
        return new MemoryPolicyBreachAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachAllocationStore newCachedPolicyBreachAllocationStore(PolicyBreachAllocationStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachAllocationStore(
                inner,
                Caches.<PolicyBreachAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachAllocation> findPolicyBreachAllocations(PolicyBreachAllocationStore store, PolicyBreachAllocationQuery query) {
        return query.apply(store.list());
    }
}
