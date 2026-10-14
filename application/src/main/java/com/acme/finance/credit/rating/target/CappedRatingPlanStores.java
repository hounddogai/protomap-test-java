package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedRatingPlanStores {
    private CappedRatingPlanStores() {}

    public static CappedRatingPlanStore newMemoryCappedRatingPlanStore() {
        return new MemoryCappedRatingPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedRatingPlanStore newCachedCappedRatingPlanStore(CappedRatingPlanStore inner, int ttl, Clock clock) {
        return new CachedCappedRatingPlanStore(inner, Caches.<CappedRatingPlan>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CappedRatingPlan> findCappedRatingPlans(CappedRatingPlanStore store, CappedRatingPlanQuery query) {
        return query.apply(store.list());
    }
}
