package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseBudgetStores {
    private LeaseBudgetStores() {}

    public static LeaseBudgetStore newMemoryLeaseBudgetStore() {
        return new MemoryLeaseBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseBudgetStore newCachedLeaseBudgetStore(LeaseBudgetStore inner, int ttl, Clock clock) {
        return new CachedLeaseBudgetStore(inner, Caches.<LeaseBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeaseBudget> findLeaseBudgets(LeaseBudgetStore store, LeaseBudgetQuery query) {
        return query.apply(store.list());
    }
}
