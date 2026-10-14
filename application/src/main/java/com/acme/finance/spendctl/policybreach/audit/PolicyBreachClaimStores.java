package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachClaimStores {
    private PolicyBreachClaimStores() {}

    public static PolicyBreachClaimStore newMemoryPolicyBreachClaimStore() {
        return new MemoryPolicyBreachClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachClaimStore newCachedPolicyBreachClaimStore(PolicyBreachClaimStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachClaimStore(inner, Caches.<PolicyBreachClaim>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachClaim> findPolicyBreachClaims(PolicyBreachClaimStore store, PolicyBreachClaimQuery query) {
        return query.apply(store.list());
    }
}
