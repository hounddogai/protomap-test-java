package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnReviewStores {
    private TaxReturnReviewStores() {}

    public static TaxReturnReviewStore newMemoryTaxReturnReviewStore() {
        return new MemoryTaxReturnReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnReviewStore newCachedTaxReturnReviewStore(TaxReturnReviewStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnReviewStore(inner, Caches.<TaxReturnReview>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxReturnReview> findTaxReturnReviews(TaxReturnReviewStore store, TaxReturnReviewQuery query) {
        return query.apply(store.list());
    }
}
