package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAllocationPolicyStores {
    private StrictAllocationPolicyStores() {}

    public static StrictAllocationPolicyStore newMemoryStrictAllocationPolicyStore() {
        return new MemoryStrictAllocationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAllocationPolicyStore newCachedStrictAllocationPolicyStore(StrictAllocationPolicyStore inner, int ttl, Clock clock) {
        return new CachedStrictAllocationPolicyStore(
                inner,
                Caches.<StrictAllocationPolicy>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictAllocationPolicy> findStrictAllocationPolicies(StrictAllocationPolicyStore store, StrictAllocationPolicyQuery query) {
        return query.apply(store.list());
    }
}
