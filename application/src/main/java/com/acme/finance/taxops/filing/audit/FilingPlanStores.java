package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingPlanStores {
    private FilingPlanStores() {}

    public static FilingPlanStore newMemoryFilingPlanStore() {
        return new MemoryFilingPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingPlanStore newCachedFilingPlanStore(FilingPlanStore inner, int ttl, Clock clock) {
        return new CachedFilingPlanStore(inner, Caches.<FilingPlan>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FilingPlan> findFilingPlans(FilingPlanStore store, FilingPlanQuery query) {
        return query.apply(store.list());
    }
}
