package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedValidationPlanStores {
    private WeightedValidationPlanStores() {}

    public static WeightedValidationPlanStore newMemoryWeightedValidationPlanStore() {
        return new MemoryWeightedValidationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedValidationPlanStore newCachedWeightedValidationPlanStore(WeightedValidationPlanStore inner, int ttl, Clock clock) {
        return new CachedWeightedValidationPlanStore(
                inner,
                Caches.<WeightedValidationPlan>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedValidationPlan> findWeightedValidationPlans(WeightedValidationPlanStore store, WeightedValidationPlanQuery query) {
        return query.apply(store.list());
    }
}
