package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationPlanStores {
    private ConsolidationPlanStores() {}

    public static ConsolidationPlanStore newMemoryConsolidationPlanStore() {
        return new MemoryConsolidationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationPlanStore newCachedConsolidationPlanStore(ConsolidationPlanStore inner, int ttl, Clock clock) {
        return new CachedConsolidationPlanStore(inner, Caches.<ConsolidationPlan>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ConsolidationPlan> findConsolidationPlans(ConsolidationPlanStore store, ConsolidationPlanQuery query) {
        return query.apply(store.list());
    }
}
