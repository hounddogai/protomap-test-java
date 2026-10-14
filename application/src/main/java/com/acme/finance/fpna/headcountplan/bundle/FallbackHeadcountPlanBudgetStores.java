package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackHeadcountPlanBudgetStores {
    private FallbackHeadcountPlanBudgetStores() {}

    public static FallbackHeadcountPlanBudgetStore newMemoryFallbackHeadcountPlanBudgetStore() {
        return new MemoryFallbackHeadcountPlanBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackHeadcountPlanBudgetStore newCachedFallbackHeadcountPlanBudgetStore(FallbackHeadcountPlanBudgetStore inner, int ttl, Clock clock) {
        return new CachedFallbackHeadcountPlanBudgetStore(
                inner,
                Caches.<FallbackHeadcountPlanBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackHeadcountPlanBudget> findFallbackHeadcountPlanBudgets(FallbackHeadcountPlanBudgetStore store, FallbackHeadcountPlanBudgetQuery query) {
        return query.apply(store.list());
    }
}
