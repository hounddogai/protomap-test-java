package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolBudgetStores {
    private PoolBudgetStores() {}

    public static PoolBudgetStore newMemoryPoolBudgetStore() {
        return new MemoryPoolBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolBudgetStore newCachedPoolBudgetStore(PoolBudgetStore inner, int ttl, Clock clock) {
        return new CachedPoolBudgetStore(inner, Caches.<PoolBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolBudget> findPoolBudgets(PoolBudgetStore store, PoolBudgetQuery query) {
        return query.apply(store.list());
    }
}
