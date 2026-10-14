package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachBudgetStores {
    private LimitBreachBudgetStores() {}

    public static LimitBreachBudgetStore newMemoryLimitBreachBudgetStore() {
        return new MemoryLimitBreachBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachBudgetStore newCachedLimitBreachBudgetStore(LimitBreachBudgetStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachBudgetStore(inner, Caches.<LimitBreachBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LimitBreachBudget> findLimitBreachBudgets(LimitBreachBudgetStore store, LimitBreachBudgetQuery query) {
        return query.apply(store.list());
    }
}
