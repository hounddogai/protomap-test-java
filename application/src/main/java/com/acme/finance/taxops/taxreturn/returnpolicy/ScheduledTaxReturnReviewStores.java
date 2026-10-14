package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledTaxReturnReviewStores {
    private ScheduledTaxReturnReviewStores() {}

    public static ScheduledTaxReturnReviewStore newMemoryScheduledTaxReturnReviewStore() {
        return new MemoryScheduledTaxReturnReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledTaxReturnReviewStore newCachedScheduledTaxReturnReviewStore(ScheduledTaxReturnReviewStore inner, int ttl, Clock clock) {
        return new CachedScheduledTaxReturnReviewStore(
                inner,
                Caches.<ScheduledTaxReturnReview>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledTaxReturnReview> findScheduledTaxReturnReviews(ScheduledTaxReturnReviewStore store, ScheduledTaxReturnReviewQuery query) {
        return query.apply(store.list());
    }
}
