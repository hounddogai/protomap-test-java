package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalAmortizationBudgetStores {
    private SeasonalAmortizationBudgetStores() {}

    public static SeasonalAmortizationBudgetStore newMemorySeasonalAmortizationBudgetStore() {
        return new MemorySeasonalAmortizationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalAmortizationBudgetStore newCachedSeasonalAmortizationBudgetStore(SeasonalAmortizationBudgetStore inner, int ttl, Clock clock) {
        return new CachedSeasonalAmortizationBudgetStore(
                inner,
                Caches.<SeasonalAmortizationBudget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalAmortizationBudget> findSeasonalAmortizationBudgets(SeasonalAmortizationBudgetStore store, SeasonalAmortizationBudgetQuery query) {
        return query.apply(store.list());
    }
}
