package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultAllocationPolicyStores {
    private DefaultAllocationPolicyStores() {}

    public static DefaultAllocationPolicyStore newMemoryDefaultAllocationPolicyStore() {
        return new MemoryDefaultAllocationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultAllocationPolicyStore newCachedDefaultAllocationPolicyStore(DefaultAllocationPolicyStore inner, int ttl, Clock clock) {
        return new CachedDefaultAllocationPolicyStore(
                inner,
                Caches.<DefaultAllocationPolicy>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultAllocationPolicy> findDefaultAllocationPolicies(DefaultAllocationPolicyStore store, DefaultAllocationPolicyQuery query) {
        return query.apply(store.list());
    }
}
