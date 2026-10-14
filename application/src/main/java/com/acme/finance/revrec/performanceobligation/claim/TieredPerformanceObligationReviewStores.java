package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPerformanceObligationReviewStores {
    private TieredPerformanceObligationReviewStores() {}

    public static TieredPerformanceObligationReviewStore newMemoryTieredPerformanceObligationReviewStore() {
        return new MemoryTieredPerformanceObligationReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPerformanceObligationReviewStore newCachedTieredPerformanceObligationReviewStore(TieredPerformanceObligationReviewStore inner, int ttl, Clock clock) {
        return new CachedTieredPerformanceObligationReviewStore(
                inner,
                Caches.<TieredPerformanceObligationReview>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredPerformanceObligationReview> findTieredPerformanceObligationReviews(TieredPerformanceObligationReviewStore store, TieredPerformanceObligationReviewQuery query) {
        return query.apply(store.list());
    }
}
