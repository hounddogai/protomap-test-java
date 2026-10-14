package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantBudgetStores {
    private CovenantBudgetStores() {}

    public static CovenantBudgetStore newMemoryCovenantBudgetStore() {
        return new MemoryCovenantBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantBudgetStore newCachedCovenantBudgetStore(CovenantBudgetStore inner, int ttl, Clock clock) {
        return new CachedCovenantBudgetStore(inner, Caches.<CovenantBudget>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CovenantBudget> findCovenantBudgets(CovenantBudgetStore store, CovenantBudgetQuery query) {
        return query.apply(store.list());
    }
}
