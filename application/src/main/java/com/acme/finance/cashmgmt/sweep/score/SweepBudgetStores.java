package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepBudgetStores {
    private SweepBudgetStores() {}

    public static SweepBudgetStore newMemorySweepBudgetStore() {
        return new MemorySweepBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepBudgetStore newCachedSweepBudgetStore(SweepBudgetStore inner, int ttl, Clock clock) {
        return new CachedSweepBudgetStore(inner, Caches.<SweepBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SweepBudget> findSweepBudgets(SweepBudgetStore store, SweepBudgetQuery query) {
        return query.apply(store.list());
    }
}
