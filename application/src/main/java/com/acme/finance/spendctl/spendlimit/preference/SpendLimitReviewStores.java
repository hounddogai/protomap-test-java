package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitReviewStores {
    private SpendLimitReviewStores() {}

    public static SpendLimitReviewStore newMemorySpendLimitReviewStore() {
        return new MemorySpendLimitReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitReviewStore newCachedSpendLimitReviewStore(SpendLimitReviewStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitReviewStore(inner, Caches.<SpendLimitReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitReview> findSpendLimitReviews(SpendLimitReviewStore store, SpendLimitReviewQuery query) {
        return query.apply(store.list());
    }
}
