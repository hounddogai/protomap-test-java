package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPolicyBreachReviewStores {
    private SeasonalPolicyBreachReviewStores() {}

    public static SeasonalPolicyBreachReviewStore newMemorySeasonalPolicyBreachReviewStore() {
        return new MemorySeasonalPolicyBreachReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPolicyBreachReviewStore newCachedSeasonalPolicyBreachReviewStore(SeasonalPolicyBreachReviewStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPolicyBreachReviewStore(
                inner,
                Caches.<SeasonalPolicyBreachReview>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPolicyBreachReview> findSeasonalPolicyBreachReviews(SeasonalPolicyBreachReviewStore store, SeasonalPolicyBreachReviewQuery query) {
        return query.apply(store.list());
    }
}
