package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationBudgetStores {
    private PerformanceObligationBudgetStores() {}

    public static PerformanceObligationBudgetStore newMemoryPerformanceObligationBudgetStore() {
        return new MemoryPerformanceObligationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationBudgetStore newCachedPerformanceObligationBudgetStore(PerformanceObligationBudgetStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationBudgetStore(
                inner,
                Caches.<PerformanceObligationBudget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationBudget> findPerformanceObligationBudgets(PerformanceObligationBudgetStore store, PerformanceObligationBudgetQuery query) {
        return query.apply(store.list());
    }
}
