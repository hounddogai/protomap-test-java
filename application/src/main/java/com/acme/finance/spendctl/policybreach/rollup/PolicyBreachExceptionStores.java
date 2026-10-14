package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachExceptionStores {
    private PolicyBreachExceptionStores() {}

    public static PolicyBreachExceptionStore newMemoryPolicyBreachExceptionStore() {
        return new MemoryPolicyBreachExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachExceptionStore newCachedPolicyBreachExceptionStore(PolicyBreachExceptionStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachExceptionStore(
                inner,
                Caches.<PolicyBreachException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachException> findPolicyBreachExceptions(PolicyBreachExceptionStore store, PolicyBreachExceptionQuery query) {
        return query.apply(store.list());
    }
}
