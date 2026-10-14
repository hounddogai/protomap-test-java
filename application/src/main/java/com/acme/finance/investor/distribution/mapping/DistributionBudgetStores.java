package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionBudgetStores {
    private DistributionBudgetStores() {}

    public static DistributionBudgetStore newMemoryDistributionBudgetStore() {
        return new MemoryDistributionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionBudgetStore newCachedDistributionBudgetStore(DistributionBudgetStore inner, int ttl, Clock clock) {
        return new CachedDistributionBudgetStore(inner, Caches.<DistributionBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DistributionBudget> findDistributionBudgets(DistributionBudgetStore store, DistributionBudgetQuery query) {
        return query.apply(store.list());
    }
}
