package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackTaxLotBudgetStores {
    private FallbackTaxLotBudgetStores() {}

    public static FallbackTaxLotBudgetStore newMemoryFallbackTaxLotBudgetStore() {
        return new MemoryFallbackTaxLotBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackTaxLotBudgetStore newCachedFallbackTaxLotBudgetStore(FallbackTaxLotBudgetStore inner, int ttl, Clock clock) {
        return new CachedFallbackTaxLotBudgetStore(
                inner,
                Caches.<FallbackTaxLotBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackTaxLotBudget> findFallbackTaxLotBudgets(FallbackTaxLotBudgetStore store, FallbackTaxLotBudgetQuery query) {
        return query.apply(store.list());
    }
}
