package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPolicyBreachRuleStores {
    private ManualPolicyBreachRuleStores() {}

    public static ManualPolicyBreachRuleStore newMemoryManualPolicyBreachRuleStore() {
        return new MemoryManualPolicyBreachRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPolicyBreachRuleStore newCachedManualPolicyBreachRuleStore(ManualPolicyBreachRuleStore inner, int ttl, Clock clock) {
        return new CachedManualPolicyBreachRuleStore(
                inner,
                Caches.<ManualPolicyBreachRule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualPolicyBreachRule> findManualPolicyBreachRules(ManualPolicyBreachRuleStore store, ManualPolicyBreachRuleQuery query) {
        return query.apply(store.list());
    }
}
