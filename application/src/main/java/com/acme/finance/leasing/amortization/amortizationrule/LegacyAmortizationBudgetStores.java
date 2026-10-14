package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAmortizationBudgetStores {
    private LegacyAmortizationBudgetStores() {}

    public static LegacyAmortizationBudgetStore newMemoryLegacyAmortizationBudgetStore() {
        return new MemoryLegacyAmortizationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAmortizationBudgetStore newCachedLegacyAmortizationBudgetStore(LegacyAmortizationBudgetStore inner, int ttl, Clock clock) {
        return new CachedLegacyAmortizationBudgetStore(
                inner,
                Caches.<LegacyAmortizationBudget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAmortizationBudget> findLegacyAmortizationBudgets(LegacyAmortizationBudgetStore store, LegacyAmortizationBudgetQuery query) {
        return query.apply(store.list());
    }
}
