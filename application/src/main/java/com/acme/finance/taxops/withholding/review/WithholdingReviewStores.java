package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingReviewStores {
    private WithholdingReviewStores() {}

    public static WithholdingReviewStore newMemoryWithholdingReviewStore() {
        return new MemoryWithholdingReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingReviewStore newCachedWithholdingReviewStore(WithholdingReviewStore inner, int ttl, Clock clock) {
        return new CachedWithholdingReviewStore(inner, Caches.<WithholdingReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<WithholdingReview> findWithholdingReviews(WithholdingReviewStore store, WithholdingReviewQuery query) {
        return query.apply(store.list());
    }
}
