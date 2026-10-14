package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedEliminationPlanStores {
    private CappedEliminationPlanStores() {}

    public static CappedEliminationPlanStore newMemoryCappedEliminationPlanStore() {
        return new MemoryCappedEliminationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedEliminationPlanStore newCachedCappedEliminationPlanStore(CappedEliminationPlanStore inner, int ttl, Clock clock) {
        return new CachedCappedEliminationPlanStore(
                inner,
                Caches.<CappedEliminationPlan>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedEliminationPlan> findCappedEliminationPlans(CappedEliminationPlanStore store, CappedEliminationPlanQuery query) {
        return query.apply(store.list());
    }
}
