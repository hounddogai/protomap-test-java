package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveNavReviewStores {
    private AdaptiveNavReviewStores() {}

    public static AdaptiveNavReviewStore newMemoryAdaptiveNavReviewStore() {
        return new MemoryAdaptiveNavReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveNavReviewStore newCachedAdaptiveNavReviewStore(AdaptiveNavReviewStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveNavReviewStore(inner, Caches.<AdaptiveNavReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AdaptiveNavReview> findAdaptiveNavReviews(AdaptiveNavReviewStore store, AdaptiveNavReviewQuery query) {
        return query.apply(store.list());
    }
}
