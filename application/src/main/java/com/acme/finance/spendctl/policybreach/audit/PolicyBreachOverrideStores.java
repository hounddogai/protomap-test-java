package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachOverrideStores {
    private PolicyBreachOverrideStores() {}

    public static PolicyBreachOverrideStore newMemoryPolicyBreachOverrideStore() {
        return new MemoryPolicyBreachOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachOverrideStore newCachedPolicyBreachOverrideStore(PolicyBreachOverrideStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachOverrideStore(
                inner,
                Caches.<PolicyBreachOverride>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachOverride> findPolicyBreachOverrides(PolicyBreachOverrideStore store, PolicyBreachOverrideQuery query) {
        return query.apply(store.list());
    }
}
