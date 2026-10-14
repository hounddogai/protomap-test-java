package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavReviewStores {
    private NavReviewStores() {}

    public static NavReviewStore newMemoryNavReviewStore() {
        return new MemoryNavReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavReviewStore newCachedNavReviewStore(NavReviewStore inner, int ttl, Clock clock) {
        return new CachedNavReviewStore(inner, Caches.<NavReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<NavReview> findNavReviews(NavReviewStore store, NavReviewQuery query) {
        return query.apply(store.list());
    }
}
