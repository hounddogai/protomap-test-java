package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachRuleStores {
    private PolicyBreachRuleStores() {}

    public static PolicyBreachRuleStore newMemoryPolicyBreachRuleStore() {
        return new MemoryPolicyBreachRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachRuleStore newCachedPolicyBreachRuleStore(PolicyBreachRuleStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachRuleStore(inner, Caches.<PolicyBreachRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachRule> findPolicyBreachRules(PolicyBreachRuleStore store, PolicyBreachRuleQuery query) {
        return query.apply(store.list());
    }
}
