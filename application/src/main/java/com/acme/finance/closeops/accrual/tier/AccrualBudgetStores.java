package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualBudgetStores {
    private AccrualBudgetStores() {}

    public static AccrualBudgetStore newMemoryAccrualBudgetStore() {
        return new MemoryAccrualBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualBudgetStore newCachedAccrualBudgetStore(AccrualBudgetStore inner, int ttl, Clock clock) {
        return new CachedAccrualBudgetStore(inner, Caches.<AccrualBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AccrualBudget> findAccrualBudgets(AccrualBudgetStore store, AccrualBudgetQuery query) {
        return query.apply(store.list());
    }
}
