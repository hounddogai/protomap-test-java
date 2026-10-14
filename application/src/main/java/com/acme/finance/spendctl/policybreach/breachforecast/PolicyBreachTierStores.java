package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachTierStores {
    private PolicyBreachTierStores() {}

    public static PolicyBreachTierStore newMemoryPolicyBreachTierStore() {
        return new MemoryPolicyBreachTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachTierStore newCachedPolicyBreachTierStore(PolicyBreachTierStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachTierStore(inner, Caches.<PolicyBreachTier>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachTier> findPolicyBreachTiers(PolicyBreachTierStore store, PolicyBreachTierQuery query) {
        return query.apply(store.list());
    }
}
