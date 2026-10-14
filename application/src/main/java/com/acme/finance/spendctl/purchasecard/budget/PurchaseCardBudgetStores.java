package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardBudgetStores {
    private PurchaseCardBudgetStores() {}

    public static PurchaseCardBudgetStore newMemoryPurchaseCardBudgetStore() {
        return new MemoryPurchaseCardBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardBudgetStore newCachedPurchaseCardBudgetStore(PurchaseCardBudgetStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardBudgetStore(inner, Caches.<PurchaseCardBudget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardBudget> findPurchaseCardBudgets(PurchaseCardBudgetStore store, PurchaseCardBudgetQuery query) {
        return query.apply(store.list());
    }
}
