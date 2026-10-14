package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepReviewStores {
    private SweepReviewStores() {}

    public static SweepReviewStore newMemorySweepReviewStore() {
        return new MemorySweepReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepReviewStore newCachedSweepReviewStore(SweepReviewStore inner, int ttl, Clock clock) {
        return new CachedSweepReviewStore(inner, Caches.<SweepReview>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SweepReview> findSweepReviews(SweepReviewStore store, SweepReviewQuery query) {
        return query.apply(store.list());
    }
}
