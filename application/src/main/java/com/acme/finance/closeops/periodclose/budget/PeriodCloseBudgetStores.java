package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseBudgetStores {
    private PeriodCloseBudgetStores() {}

    public static PeriodCloseBudgetStore newMemoryPeriodCloseBudgetStore() {
        return new MemoryPeriodCloseBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseBudgetStore newCachedPeriodCloseBudgetStore(PeriodCloseBudgetStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseBudgetStore(inner, Caches.<PeriodCloseBudget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseBudget> findPeriodCloseBudgets(PeriodCloseBudgetStore store, PeriodCloseBudgetQuery query) {
        return query.apply(store.list());
    }
}
