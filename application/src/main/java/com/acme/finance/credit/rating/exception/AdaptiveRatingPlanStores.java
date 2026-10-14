package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveRatingPlanStores {
    private AdaptiveRatingPlanStores() {}

    public static AdaptiveRatingPlanStore newMemoryAdaptiveRatingPlanStore() {
        return new MemoryAdaptiveRatingPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveRatingPlanStore newCachedAdaptiveRatingPlanStore(AdaptiveRatingPlanStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveRatingPlanStore(inner, Caches.<AdaptiveRatingPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AdaptiveRatingPlan> findAdaptiveRatingPlans(AdaptiveRatingPlanStore store, AdaptiveRatingPlanQuery query) {
        return query.apply(store.list());
    }
}
