package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceBudgetStores {
    private VarianceBudgetStores() {}

    public static VarianceBudgetStore newMemoryVarianceBudgetStore() {
        return new MemoryVarianceBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceBudgetStore newCachedVarianceBudgetStore(VarianceBudgetStore inner, int ttl, Clock clock) {
        return new CachedVarianceBudgetStore(inner, Caches.<VarianceBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<VarianceBudget> findVarianceBudgets(VarianceBudgetStore store, VarianceBudgetQuery query) {
        return query.apply(store.list());
    }
}
