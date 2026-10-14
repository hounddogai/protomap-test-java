package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionReviewStores {
    private PlanVersionReviewStores() {}

    public static PlanVersionReviewStore newMemoryPlanVersionReviewStore() {
        return new MemoryPlanVersionReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionReviewStore newCachedPlanVersionReviewStore(PlanVersionReviewStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionReviewStore(inner, Caches.<PlanVersionReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PlanVersionReview> findPlanVersionReviews(PlanVersionReviewStore store, PlanVersionReviewQuery query) {
        return query.apply(store.list());
    }
}
