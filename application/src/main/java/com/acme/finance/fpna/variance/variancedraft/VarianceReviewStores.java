package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceReviewStores {
    private VarianceReviewStores() {}

    public static VarianceReviewStore newMemoryVarianceReviewStore() {
        return new MemoryVarianceReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceReviewStore newCachedVarianceReviewStore(VarianceReviewStore inner, int ttl, Clock clock) {
        return new CachedVarianceReviewStore(inner, Caches.<VarianceReview>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VarianceReview> findVarianceReviews(VarianceReviewStore store, VarianceReviewQuery query) {
        return query.apply(store.list());
    }
}
