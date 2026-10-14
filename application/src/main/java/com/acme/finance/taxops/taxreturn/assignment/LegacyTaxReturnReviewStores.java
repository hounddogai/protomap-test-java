package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyTaxReturnReviewStores {
    private LegacyTaxReturnReviewStores() {}

    public static LegacyTaxReturnReviewStore newMemoryLegacyTaxReturnReviewStore() {
        return new MemoryLegacyTaxReturnReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyTaxReturnReviewStore newCachedLegacyTaxReturnReviewStore(LegacyTaxReturnReviewStore inner, int ttl, Clock clock) {
        return new CachedLegacyTaxReturnReviewStore(
                inner,
                Caches.<LegacyTaxReturnReview>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LegacyTaxReturnReview> findLegacyTaxReturnReviews(LegacyTaxReturnReviewStore store, LegacyTaxReturnReviewQuery query) {
        return query.apply(store.list());
    }
}
