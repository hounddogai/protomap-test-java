package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingSpendLimitReviewStores {
    private RollingSpendLimitReviewStores() {}

    public static RollingSpendLimitReviewStore newMemoryRollingSpendLimitReviewStore() {
        return new MemoryRollingSpendLimitReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingSpendLimitReviewStore newCachedRollingSpendLimitReviewStore(RollingSpendLimitReviewStore inner, int ttl, Clock clock) {
        return new CachedRollingSpendLimitReviewStore(
                inner,
                Caches.<RollingSpendLimitReview>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingSpendLimitReview> findRollingSpendLimitReviews(RollingSpendLimitReviewStore store, RollingSpendLimitReviewQuery query) {
        return query.apply(store.list());
    }
}
