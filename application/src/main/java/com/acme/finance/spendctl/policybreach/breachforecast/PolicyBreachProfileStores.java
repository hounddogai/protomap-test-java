package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachProfileStores {
    private PolicyBreachProfileStores() {}

    public static PolicyBreachProfileStore newMemoryPolicyBreachProfileStore() {
        return new MemoryPolicyBreachProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachProfileStore newCachedPolicyBreachProfileStore(PolicyBreachProfileStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachProfileStore(
                inner,
                Caches.<PolicyBreachProfile>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachProfile> findPolicyBreachProfiles(PolicyBreachProfileStore store, PolicyBreachProfileQuery query) {
        return query.apply(store.list());
    }
}
