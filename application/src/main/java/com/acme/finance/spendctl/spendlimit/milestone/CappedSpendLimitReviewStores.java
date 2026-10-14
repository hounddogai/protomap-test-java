package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedSpendLimitReviewStores {
    private CappedSpendLimitReviewStores() {}

    public static CappedSpendLimitReviewStore newMemoryCappedSpendLimitReviewStore() {
        return new MemoryCappedSpendLimitReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedSpendLimitReviewStore newCachedCappedSpendLimitReviewStore(CappedSpendLimitReviewStore inner, int ttl, Clock clock) {
        return new CachedCappedSpendLimitReviewStore(
                inner,
                Caches.<CappedSpendLimitReview>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedSpendLimitReview> findCappedSpendLimitReviews(CappedSpendLimitReviewStore store, CappedSpendLimitReviewQuery query) {
        return query.apply(store.list());
    }
}
