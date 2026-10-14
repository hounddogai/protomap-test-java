package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryRatingPlanStores {
    private PrimaryRatingPlanStores() {}

    public static PrimaryRatingPlanStore newMemoryPrimaryRatingPlanStore() {
        return new MemoryPrimaryRatingPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryRatingPlanStore newCachedPrimaryRatingPlanStore(PrimaryRatingPlanStore inner, int ttl, Clock clock) {
        return new CachedPrimaryRatingPlanStore(inner, Caches.<PrimaryRatingPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PrimaryRatingPlan> findPrimaryRatingPlans(PrimaryRatingPlanStore store, PrimaryRatingPlanQuery query) {
        return query.apply(store.list());
    }
}
