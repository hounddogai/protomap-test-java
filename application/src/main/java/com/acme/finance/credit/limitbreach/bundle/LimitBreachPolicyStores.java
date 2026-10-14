package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachPolicyStores {
    private LimitBreachPolicyStores() {}

    public static LimitBreachPolicyStore newMemoryLimitBreachPolicyStore() {
        return new MemoryLimitBreachPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachPolicyStore newCachedLimitBreachPolicyStore(LimitBreachPolicyStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachPolicyStore(inner, Caches.<LimitBreachPolicy>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LimitBreachPolicy> findLimitBreachPolicies(LimitBreachPolicyStore store, LimitBreachPolicyQuery query) {
        return query.apply(store.list());
    }
}
