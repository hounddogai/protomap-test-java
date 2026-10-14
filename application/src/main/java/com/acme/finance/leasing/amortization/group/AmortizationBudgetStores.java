package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationBudgetStores {
    private AmortizationBudgetStores() {}

    public static AmortizationBudgetStore newMemoryAmortizationBudgetStore() {
        return new MemoryAmortizationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationBudgetStore newCachedAmortizationBudgetStore(AmortizationBudgetStore inner, int ttl, Clock clock) {
        return new CachedAmortizationBudgetStore(inner, Caches.<AmortizationBudget>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AmortizationBudget> findAmortizationBudgets(AmortizationBudgetStore store, AmortizationBudgetQuery query) {
        return query.apply(store.list());
    }
}
