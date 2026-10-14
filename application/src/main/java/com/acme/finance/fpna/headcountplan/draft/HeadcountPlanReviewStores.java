package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanReviewStores {
    private HeadcountPlanReviewStores() {}

    public static HeadcountPlanReviewStore newMemoryHeadcountPlanReviewStore() {
        return new MemoryHeadcountPlanReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanReviewStore newCachedHeadcountPlanReviewStore(HeadcountPlanReviewStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanReviewStore(
                inner,
                Caches.<HeadcountPlanReview>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanReview> findHeadcountPlanReviews(HeadcountPlanReviewStore store, HeadcountPlanReviewQuery query) {
        return query.apply(store.list());
    }
}
