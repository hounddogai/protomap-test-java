package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPolicyBreachBudgetStores {
    private SeasonalPolicyBreachBudgetStores() {}

    public static SeasonalPolicyBreachBudgetStore newMemorySeasonalPolicyBreachBudgetStore() {
        return new MemorySeasonalPolicyBreachBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPolicyBreachBudgetStore newCachedSeasonalPolicyBreachBudgetStore(SeasonalPolicyBreachBudgetStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPolicyBreachBudgetStore(
                inner,
                Caches.<SeasonalPolicyBreachBudget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPolicyBreachBudget> findSeasonalPolicyBreachBudgets(SeasonalPolicyBreachBudgetStore store, SeasonalPolicyBreachBudgetQuery query) {
        return query.apply(store.list());
    }
}
