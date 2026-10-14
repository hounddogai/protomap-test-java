package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationBudgetStores {
    private ValidationBudgetStores() {}

    public static ValidationBudgetStore newMemoryValidationBudgetStore() {
        return new MemoryValidationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationBudgetStore newCachedValidationBudgetStore(ValidationBudgetStore inner, int ttl, Clock clock) {
        return new CachedValidationBudgetStore(inner, Caches.<ValidationBudget>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ValidationBudget> findValidationBudgets(ValidationBudgetStore store, ValidationBudgetQuery query) {
        return query.apply(store.list());
    }
}
