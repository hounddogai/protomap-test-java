package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPoolBudgetStores {
    private TieredPoolBudgetStores() {}

    public static TieredPoolBudgetStore newMemoryTieredPoolBudgetStore() {
        return new MemoryTieredPoolBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPoolBudgetStore newCachedTieredPoolBudgetStore(TieredPoolBudgetStore inner, int ttl, Clock clock) {
        return new CachedTieredPoolBudgetStore(inner, Caches.<TieredPoolBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TieredPoolBudget> findTieredPoolBudgets(TieredPoolBudgetStore store, TieredPoolBudgetQuery query) {
        return query.apply(store.list());
    }
}
