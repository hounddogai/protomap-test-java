package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedHeadcountPlanReviewStores {
    private BatchedHeadcountPlanReviewStores() {}

    public static BatchedHeadcountPlanReviewStore newMemoryBatchedHeadcountPlanReviewStore() {
        return new MemoryBatchedHeadcountPlanReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedHeadcountPlanReviewStore newCachedBatchedHeadcountPlanReviewStore(BatchedHeadcountPlanReviewStore inner, int ttl, Clock clock) {
        return new CachedBatchedHeadcountPlanReviewStore(
                inner,
                Caches.<BatchedHeadcountPlanReview>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedHeadcountPlanReview> findBatchedHeadcountPlanReviews(BatchedHeadcountPlanReviewStore store, BatchedHeadcountPlanReviewQuery query) {
        return query.apply(store.list());
    }
}
