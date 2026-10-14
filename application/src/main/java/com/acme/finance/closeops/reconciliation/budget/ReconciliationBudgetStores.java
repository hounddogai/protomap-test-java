package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationBudgetStores {
    private ReconciliationBudgetStores() {}

    public static ReconciliationBudgetStore newMemoryReconciliationBudgetStore() {
        return new MemoryReconciliationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationBudgetStore newCachedReconciliationBudgetStore(ReconciliationBudgetStore inner, int ttl, Clock clock) {
        return new CachedReconciliationBudgetStore(
                inner,
                Caches.<ReconciliationBudget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationBudget> findReconciliationBudgets(ReconciliationBudgetStore store, ReconciliationBudgetQuery query) {
        return query.apply(store.list());
    }
}
