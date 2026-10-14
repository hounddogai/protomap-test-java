package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotBudgetStores {
    private TaxLotBudgetStores() {}

    public static TaxLotBudgetStore newMemoryTaxLotBudgetStore() {
        return new MemoryTaxLotBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotBudgetStore newCachedTaxLotBudgetStore(TaxLotBudgetStore inner, int ttl, Clock clock) {
        return new CachedTaxLotBudgetStore(inner, Caches.<TaxLotBudget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotBudget> findTaxLotBudgets(TaxLotBudgetStore store, TaxLotBudgetQuery query) {
        return query.apply(store.list());
    }
}
