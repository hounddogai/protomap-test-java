package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedValidationReviewStores {
    private BatchedValidationReviewStores() {}

    public static BatchedValidationReviewStore newMemoryBatchedValidationReviewStore() {
        return new MemoryBatchedValidationReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedValidationReviewStore newCachedBatchedValidationReviewStore(BatchedValidationReviewStore inner, int ttl, Clock clock) {
        return new CachedBatchedValidationReviewStore(
                inner,
                Caches.<BatchedValidationReview>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedValidationReview> findBatchedValidationReviews(BatchedValidationReviewStore store, BatchedValidationReviewQuery query) {
        return query.apply(store.list());
    }
}
