package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultSpendLimitReviewStores {
    private DefaultSpendLimitReviewStores() {}

    public static DefaultSpendLimitReviewStore newMemoryDefaultSpendLimitReviewStore() {
        return new MemoryDefaultSpendLimitReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultSpendLimitReviewStore newCachedDefaultSpendLimitReviewStore(DefaultSpendLimitReviewStore inner, int ttl, Clock clock) {
        return new CachedDefaultSpendLimitReviewStore(
                inner,
                Caches.<DefaultSpendLimitReview>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultSpendLimitReview> findDefaultSpendLimitReviews(DefaultSpendLimitReviewStore store, DefaultSpendLimitReviewQuery query) {
        return query.apply(store.list());
    }
}
