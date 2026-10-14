package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallPolicyStores {
    private CapitalCallPolicyStores() {}

    public static CapitalCallPolicyStore newMemoryCapitalCallPolicyStore() {
        return new MemoryCapitalCallPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallPolicyStore newCachedCapitalCallPolicyStore(CapitalCallPolicyStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallPolicyStore(inner, Caches.<CapitalCallPolicy>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CapitalCallPolicy> findCapitalCallPolicies(CapitalCallPolicyStore store, CapitalCallPolicyQuery query) {
        return query.apply(store.list());
    }
}
