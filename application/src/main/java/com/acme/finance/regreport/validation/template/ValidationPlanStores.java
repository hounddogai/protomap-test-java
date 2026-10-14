package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationPlanStores {
    private ValidationPlanStores() {}

    public static ValidationPlanStore newMemoryValidationPlanStore() {
        return new MemoryValidationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationPlanStore newCachedValidationPlanStore(ValidationPlanStore inner, int ttl, Clock clock) {
        return new CachedValidationPlanStore(inner, Caches.<ValidationPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ValidationPlan> findValidationPlans(ValidationPlanStore store, ValidationPlanQuery query) {
        return query.apply(store.list());
    }
}
