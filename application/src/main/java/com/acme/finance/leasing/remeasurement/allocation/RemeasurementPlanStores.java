package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementPlanStores {
    private RemeasurementPlanStores() {}

    public static RemeasurementPlanStore newMemoryRemeasurementPlanStore() {
        return new MemoryRemeasurementPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementPlanStore newCachedRemeasurementPlanStore(RemeasurementPlanStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementPlanStore(inner, Caches.<RemeasurementPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RemeasurementPlan> findRemeasurementPlans(RemeasurementPlanStore store, RemeasurementPlanQuery query) {
        return query.apply(store.list());
    }
}
