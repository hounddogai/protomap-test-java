package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachRequestStores {
    private PolicyBreachRequestStores() {}

    public static PolicyBreachRequestStore newMemoryPolicyBreachRequestStore() {
        return new MemoryPolicyBreachRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachRequestStore newCachedPolicyBreachRequestStore(PolicyBreachRequestStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachRequestStore(inner, Caches.<PolicyBreachRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachRequest> findPolicyBreachRequests(PolicyBreachRequestStore store, PolicyBreachRequestQuery query) {
        return query.apply(store.list());
    }
}
