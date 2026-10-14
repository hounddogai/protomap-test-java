package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachBudgetStores {
    private PolicyBreachBudgetStores() {}

    public static PolicyBreachBudgetStore newMemoryPolicyBreachBudgetStore() {
        return new MemoryPolicyBreachBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachBudgetStore newCachedPolicyBreachBudgetStore(PolicyBreachBudgetStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachBudgetStore(inner, Caches.<PolicyBreachBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachBudget> findPolicyBreachBudgets(PolicyBreachBudgetStore store, PolicyBreachBudgetQuery query) {
        return query.apply(store.list());
    }
}
