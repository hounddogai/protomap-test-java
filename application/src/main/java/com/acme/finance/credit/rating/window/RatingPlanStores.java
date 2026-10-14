package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingPlanStores {
    private RatingPlanStores() {}

    public static RatingPlanStore newMemoryRatingPlanStore() {
        return new MemoryRatingPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingPlanStore newCachedRatingPlanStore(RatingPlanStore inner, int ttl, Clock clock) {
        return new CachedRatingPlanStore(inner, Caches.<RatingPlan>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RatingPlan> findRatingPlans(RatingPlanStore store, RatingPlanQuery query) {
        return query.apply(store.list());
    }
}
