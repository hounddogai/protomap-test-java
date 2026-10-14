package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachTargetStores {
    private PolicyBreachTargetStores() {}

    public static PolicyBreachTargetStore newMemoryPolicyBreachTargetStore() {
        return new MemoryPolicyBreachTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachTargetStore newCachedPolicyBreachTargetStore(PolicyBreachTargetStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachTargetStore(inner, Caches.<PolicyBreachTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachTarget> findPolicyBreachTargets(PolicyBreachTargetStore store, PolicyBreachTargetQuery query) {
        return query.apply(store.list());
    }
}
