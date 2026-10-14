package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictTaxReturnReviewStores {
    private StrictTaxReturnReviewStores() {}

    public static StrictTaxReturnReviewStore newMemoryStrictTaxReturnReviewStore() {
        return new MemoryStrictTaxReturnReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictTaxReturnReviewStore newCachedStrictTaxReturnReviewStore(StrictTaxReturnReviewStore inner, int ttl, Clock clock) {
        return new CachedStrictTaxReturnReviewStore(
                inner,
                Caches.<StrictTaxReturnReview>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictTaxReturnReview> findStrictTaxReturnReviews(StrictTaxReturnReviewStore store, StrictTaxReturnReviewQuery query) {
        return query.apply(store.list());
    }
}
