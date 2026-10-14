package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingPlanVersionBudgetStores {
    private PendingPlanVersionBudgetStores() {}

    public static PendingPlanVersionBudgetStore newMemoryPendingPlanVersionBudgetStore() {
        return new MemoryPendingPlanVersionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingPlanVersionBudgetStore newCachedPendingPlanVersionBudgetStore(PendingPlanVersionBudgetStore inner, int ttl, Clock clock) {
        return new CachedPendingPlanVersionBudgetStore(
                inner,
                Caches.<PendingPlanVersionBudget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingPlanVersionBudget> findPendingPlanVersionBudgets(PendingPlanVersionBudgetStore store, PendingPlanVersionBudgetQuery query) {
        return query.apply(store.list());
    }
}
