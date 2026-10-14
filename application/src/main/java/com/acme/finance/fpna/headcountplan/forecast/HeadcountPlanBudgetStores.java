package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanBudgetStores {
    private HeadcountPlanBudgetStores() {}

    public static HeadcountPlanBudgetStore newMemoryHeadcountPlanBudgetStore() {
        return new MemoryHeadcountPlanBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanBudgetStore newCachedHeadcountPlanBudgetStore(HeadcountPlanBudgetStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanBudgetStore(
                inner,
                Caches.<HeadcountPlanBudget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanBudget> findHeadcountPlanBudgets(HeadcountPlanBudgetStore store, HeadcountPlanBudgetQuery query) {
        return query.apply(store.list());
    }
}
