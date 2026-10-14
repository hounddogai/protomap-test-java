package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictValidationBudgetStores {
    private StrictValidationBudgetStores() {}

    public static StrictValidationBudgetStore newMemoryStrictValidationBudgetStore() {
        return new MemoryStrictValidationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictValidationBudgetStore newCachedStrictValidationBudgetStore(StrictValidationBudgetStore inner, int ttl, Clock clock) {
        return new CachedStrictValidationBudgetStore(
                inner,
                Caches.<StrictValidationBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictValidationBudget> findStrictValidationBudgets(StrictValidationBudgetStore store, StrictValidationBudgetQuery query) {
        return query.apply(store.list());
    }
}
