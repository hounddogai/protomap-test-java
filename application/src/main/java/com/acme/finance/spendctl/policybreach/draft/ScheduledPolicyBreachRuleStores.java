package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPolicyBreachRuleStores {
    private ScheduledPolicyBreachRuleStores() {}

    public static ScheduledPolicyBreachRuleStore newMemoryScheduledPolicyBreachRuleStore() {
        return new MemoryScheduledPolicyBreachRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPolicyBreachRuleStore newCachedScheduledPolicyBreachRuleStore(ScheduledPolicyBreachRuleStore inner, int ttl, Clock clock) {
        return new CachedScheduledPolicyBreachRuleStore(
                inner,
                Caches.<ScheduledPolicyBreachRule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPolicyBreachRule> findScheduledPolicyBreachRules(ScheduledPolicyBreachRuleStore store, ScheduledPolicyBreachRuleQuery query) {
        return query.apply(store.list());
    }
}
