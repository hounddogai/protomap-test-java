package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionBudgetStores {
    private PlanVersionBudgetStores() {}

    public static PlanVersionBudgetStore newMemoryPlanVersionBudgetStore() {
        return new MemoryPlanVersionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionBudgetStore newCachedPlanVersionBudgetStore(PlanVersionBudgetStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionBudgetStore(inner, Caches.<PlanVersionBudget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PlanVersionBudget> findPlanVersionBudgets(PlanVersionBudgetStore store, PlanVersionBudgetQuery query) {
        return query.apply(store.list());
    }
}
