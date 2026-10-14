package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastBudgetStores {
    private ForecastBudgetStores() {}

    public static ForecastBudgetStore newMemoryForecastBudgetStore() {
        return new MemoryForecastBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastBudgetStore newCachedForecastBudgetStore(ForecastBudgetStore inner, int ttl, Clock clock) {
        return new CachedForecastBudgetStore(inner, Caches.<ForecastBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastBudget> findForecastBudgets(ForecastBudgetStore store, ForecastBudgetQuery query) {
        return query.apply(store.list());
    }
}
