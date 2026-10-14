package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictRemeasurementPlanStores {
    private StrictRemeasurementPlanStores() {}

    public static StrictRemeasurementPlanStore newMemoryStrictRemeasurementPlanStore() {
        return new MemoryStrictRemeasurementPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictRemeasurementPlanStore newCachedStrictRemeasurementPlanStore(StrictRemeasurementPlanStore inner, int ttl, Clock clock) {
        return new CachedStrictRemeasurementPlanStore(
                inner,
                Caches.<StrictRemeasurementPlan>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictRemeasurementPlan> findStrictRemeasurementPlans(StrictRemeasurementPlanStore store, StrictRemeasurementPlanQuery query) {
        return query.apply(store.list());
    }
}
