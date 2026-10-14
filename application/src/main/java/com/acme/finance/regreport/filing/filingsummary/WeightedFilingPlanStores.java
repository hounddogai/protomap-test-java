package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedFilingPlanStores {
    private WeightedFilingPlanStores() {}

    public static WeightedFilingPlanStore newMemoryWeightedFilingPlanStore() {
        return new MemoryWeightedFilingPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedFilingPlanStore newCachedWeightedFilingPlanStore(WeightedFilingPlanStore inner, int ttl, Clock clock) {
        return new CachedWeightedFilingPlanStore(inner, Caches.<WeightedFilingPlan>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<WeightedFilingPlan> findWeightedFilingPlans(WeightedFilingPlanStore store, WeightedFilingPlanQuery query) {
        return query.apply(store.list());
    }
}
