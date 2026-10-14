package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavBudgetStores {
    private NavBudgetStores() {}

    public static NavBudgetStore newMemoryNavBudgetStore() {
        return new MemoryNavBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavBudgetStore newCachedNavBudgetStore(NavBudgetStore inner, int ttl, Clock clock) {
        return new CachedNavBudgetStore(inner, Caches.<NavBudget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NavBudget> findNavBudgets(NavBudgetStore store, NavBudgetQuery query) {
        return query.apply(store.list());
    }
}
