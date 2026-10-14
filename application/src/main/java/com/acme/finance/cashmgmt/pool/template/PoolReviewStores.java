package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolReviewStores {
    private PoolReviewStores() {}

    public static PoolReviewStore newMemoryPoolReviewStore() {
        return new MemoryPoolReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolReviewStore newCachedPoolReviewStore(PoolReviewStore inner, int ttl, Clock clock) {
        return new CachedPoolReviewStore(inner, Caches.<PoolReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PoolReview> findPoolReviews(PoolReviewStore store, PoolReviewQuery query) {
        return query.apply(store.list());
    }
}
