package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalLimitBreachBudgetStores {
    private GlobalLimitBreachBudgetStores() {}

    public static GlobalLimitBreachBudgetStore newMemoryGlobalLimitBreachBudgetStore() {
        return new MemoryGlobalLimitBreachBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalLimitBreachBudgetStore newCachedGlobalLimitBreachBudgetStore(GlobalLimitBreachBudgetStore inner, int ttl, Clock clock) {
        return new CachedGlobalLimitBreachBudgetStore(
                inner,
                Caches.<GlobalLimitBreachBudget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalLimitBreachBudget> findGlobalLimitBreachBudgets(GlobalLimitBreachBudgetStore store, GlobalLimitBreachBudgetQuery query) {
        return query.apply(store.list());
    }
}
