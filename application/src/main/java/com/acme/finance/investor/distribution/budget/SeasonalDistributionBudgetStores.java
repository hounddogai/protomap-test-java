package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalDistributionBudgetStores {
    private SeasonalDistributionBudgetStores() {}

    public static SeasonalDistributionBudgetStore newMemorySeasonalDistributionBudgetStore() {
        return new MemorySeasonalDistributionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalDistributionBudgetStore newCachedSeasonalDistributionBudgetStore(SeasonalDistributionBudgetStore inner, int ttl, Clock clock) {
        return new CachedSeasonalDistributionBudgetStore(
                inner,
                Caches.<SeasonalDistributionBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalDistributionBudget> findSeasonalDistributionBudgets(SeasonalDistributionBudgetStore store, SeasonalDistributionBudgetQuery query) {
        return query.apply(store.list());
    }
}
