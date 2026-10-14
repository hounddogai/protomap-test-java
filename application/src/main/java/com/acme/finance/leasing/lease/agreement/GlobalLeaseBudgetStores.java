package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalLeaseBudgetStores {
    private GlobalLeaseBudgetStores() {}

    public static GlobalLeaseBudgetStore newMemoryGlobalLeaseBudgetStore() {
        return new MemoryGlobalLeaseBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalLeaseBudgetStore newCachedGlobalLeaseBudgetStore(GlobalLeaseBudgetStore inner, int ttl, Clock clock) {
        return new CachedGlobalLeaseBudgetStore(inner, Caches.<GlobalLeaseBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<GlobalLeaseBudget> findGlobalLeaseBudgets(GlobalLeaseBudgetStore store, GlobalLeaseBudgetQuery query) {
        return query.apply(store.list());
    }
}
