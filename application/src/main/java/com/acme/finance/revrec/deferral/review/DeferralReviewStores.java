package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralReviewStores {
    private DeferralReviewStores() {}

    public static DeferralReviewStore newMemoryDeferralReviewStore() {
        return new MemoryDeferralReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralReviewStore newCachedDeferralReviewStore(DeferralReviewStore inner, int ttl, Clock clock) {
        return new CachedDeferralReviewStore(inner, Caches.<DeferralReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DeferralReview> findDeferralReviews(DeferralReviewStore store, DeferralReviewQuery query) {
        return query.apply(store.list());
    }
}
