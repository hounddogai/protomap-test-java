package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachReviewStores {
    private LimitBreachReviewStores() {}

    public static LimitBreachReviewStore newMemoryLimitBreachReviewStore() {
        return new MemoryLimitBreachReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachReviewStore newCachedLimitBreachReviewStore(LimitBreachReviewStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachReviewStore(inner, Caches.<LimitBreachReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LimitBreachReview> findLimitBreachReviews(LimitBreachReviewStore store, LimitBreachReviewQuery query) {
        return query.apply(store.list());
    }
}
