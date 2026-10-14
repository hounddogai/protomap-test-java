package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallReviewStores {
    private CapitalCallReviewStores() {}

    public static CapitalCallReviewStore newMemoryCapitalCallReviewStore() {
        return new MemoryCapitalCallReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallReviewStore newCachedCapitalCallReviewStore(CapitalCallReviewStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallReviewStore(inner, Caches.<CapitalCallReview>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CapitalCallReview> findCapitalCallReviews(CapitalCallReviewStore store, CapitalCallReviewQuery query) {
        return query.apply(store.list());
    }
}
