package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCapitalCallReviewStores {
    private BatchedCapitalCallReviewStores() {}

    public static BatchedCapitalCallReviewStore newMemoryBatchedCapitalCallReviewStore() {
        return new MemoryBatchedCapitalCallReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCapitalCallReviewStore newCachedBatchedCapitalCallReviewStore(BatchedCapitalCallReviewStore inner, int ttl, Clock clock) {
        return new CachedBatchedCapitalCallReviewStore(
                inner,
                Caches.<BatchedCapitalCallReview>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCapitalCallReview> findBatchedCapitalCallReviews(BatchedCapitalCallReviewStore store, BatchedCapitalCallReviewQuery query) {
        return query.apply(store.list());
    }
}
