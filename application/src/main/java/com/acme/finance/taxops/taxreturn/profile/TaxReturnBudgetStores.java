package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnBudgetStores {
    private TaxReturnBudgetStores() {}

    public static TaxReturnBudgetStore newMemoryTaxReturnBudgetStore() {
        return new MemoryTaxReturnBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnBudgetStore newCachedTaxReturnBudgetStore(TaxReturnBudgetStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnBudgetStore(inner, Caches.<TaxReturnBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxReturnBudget> findTaxReturnBudgets(TaxReturnBudgetStore store, TaxReturnBudgetQuery query) {
        return query.apply(store.list());
    }
}
