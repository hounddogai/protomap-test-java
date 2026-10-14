package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingRemeasurementPlanStores {
    private RollingRemeasurementPlanStores() {}

    public static RollingRemeasurementPlanStore newMemoryRollingRemeasurementPlanStore() {
        return new MemoryRollingRemeasurementPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingRemeasurementPlanStore newCachedRollingRemeasurementPlanStore(RollingRemeasurementPlanStore inner, int ttl, Clock clock) {
        return new CachedRollingRemeasurementPlanStore(
                inner,
                Caches.<RollingRemeasurementPlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingRemeasurementPlan> findRollingRemeasurementPlans(RollingRemeasurementPlanStore store, RollingRemeasurementPlanQuery query) {
        return query.apply(store.list());
    }
}
