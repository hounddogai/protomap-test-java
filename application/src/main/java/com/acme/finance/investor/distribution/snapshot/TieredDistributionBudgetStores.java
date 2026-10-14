package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredDistributionBudgetStores {
    private TieredDistributionBudgetStores() {}

    public static TieredDistributionBudgetStore newMemoryTieredDistributionBudgetStore() {
        return new MemoryTieredDistributionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredDistributionBudgetStore newCachedTieredDistributionBudgetStore(TieredDistributionBudgetStore inner, int ttl, Clock clock) {
        return new CachedTieredDistributionBudgetStore(
                inner,
                Caches.<TieredDistributionBudget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredDistributionBudget> findTieredDistributionBudgets(TieredDistributionBudgetStore store, TieredDistributionBudgetQuery query) {
        return query.apply(store.list());
    }
}
