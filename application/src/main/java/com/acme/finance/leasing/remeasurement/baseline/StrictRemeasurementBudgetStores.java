package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictRemeasurementBudgetStores {
    private StrictRemeasurementBudgetStores() {}

    public static StrictRemeasurementBudgetStore newMemoryStrictRemeasurementBudgetStore() {
        return new MemoryStrictRemeasurementBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictRemeasurementBudgetStore newCachedStrictRemeasurementBudgetStore(StrictRemeasurementBudgetStore inner, int ttl, Clock clock) {
        return new CachedStrictRemeasurementBudgetStore(
                inner,
                Caches.<StrictRemeasurementBudget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictRemeasurementBudget> findStrictRemeasurementBudgets(StrictRemeasurementBudgetStore store, StrictRemeasurementBudgetQuery query) {
        return query.apply(store.list());
    }
}
