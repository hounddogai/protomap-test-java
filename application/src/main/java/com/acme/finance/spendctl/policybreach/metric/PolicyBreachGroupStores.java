package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachGroupStores {
    private PolicyBreachGroupStores() {}

    public static PolicyBreachGroupStore newMemoryPolicyBreachGroupStore() {
        return new MemoryPolicyBreachGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachGroupStore newCachedPolicyBreachGroupStore(PolicyBreachGroupStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachGroupStore(inner, Caches.<PolicyBreachGroup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachGroup> findPolicyBreachGroups(PolicyBreachGroupStore store, PolicyBreachGroupQuery query) {
        return query.apply(store.list());
    }
}
