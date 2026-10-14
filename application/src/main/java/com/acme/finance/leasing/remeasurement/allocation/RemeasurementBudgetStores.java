package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementBudgetStores {
    private RemeasurementBudgetStores() {}

    public static RemeasurementBudgetStore newMemoryRemeasurementBudgetStore() {
        return new MemoryRemeasurementBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementBudgetStore newCachedRemeasurementBudgetStore(RemeasurementBudgetStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementBudgetStore(
                inner,
                Caches.<RemeasurementBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementBudget> findRemeasurementBudgets(RemeasurementBudgetStore store, RemeasurementBudgetQuery query) {
        return query.apply(store.list());
    }
}
