package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationPlanStores {
    private EliminationPlanStores() {}

    public static EliminationPlanStore newMemoryEliminationPlanStore() {
        return new MemoryEliminationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationPlanStore newCachedEliminationPlanStore(EliminationPlanStore inner, int ttl, Clock clock) {
        return new CachedEliminationPlanStore(inner, Caches.<EliminationPlan>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<EliminationPlan> findEliminationPlans(EliminationPlanStore store, EliminationPlanQuery query) {
        return query.apply(store.list());
    }
}
