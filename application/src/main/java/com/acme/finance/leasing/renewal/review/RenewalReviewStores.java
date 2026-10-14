package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalReviewStores {
    private RenewalReviewStores() {}

    public static RenewalReviewStore newMemoryRenewalReviewStore() {
        return new MemoryRenewalReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalReviewStore newCachedRenewalReviewStore(RenewalReviewStore inner, int ttl, Clock clock) {
        return new CachedRenewalReviewStore(inner, Caches.<RenewalReview>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RenewalReview> findRenewalReviews(RenewalReviewStore store, RenewalReviewQuery query) {
        return query.apply(store.list());
    }
}
