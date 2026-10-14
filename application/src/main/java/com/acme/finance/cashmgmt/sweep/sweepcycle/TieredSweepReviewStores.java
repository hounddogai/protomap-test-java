package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredSweepReviewStores {
    private TieredSweepReviewStores() {}

    public static TieredSweepReviewStore newMemoryTieredSweepReviewStore() {
        return new MemoryTieredSweepReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredSweepReviewStore newCachedTieredSweepReviewStore(TieredSweepReviewStore inner, int ttl, Clock clock) {
        return new CachedTieredSweepReviewStore(inner, Caches.<TieredSweepReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TieredSweepReview> findTieredSweepReviews(TieredSweepReviewStore store, TieredSweepReviewQuery query) {
        return query.apply(store.list());
    }
}
