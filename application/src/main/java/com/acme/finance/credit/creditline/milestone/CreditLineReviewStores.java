package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineReviewStores {
    private CreditLineReviewStores() {}

    public static CreditLineReviewStore newMemoryCreditLineReviewStore() {
        return new MemoryCreditLineReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineReviewStore newCachedCreditLineReviewStore(CreditLineReviewStore inner, int ttl, Clock clock) {
        return new CachedCreditLineReviewStore(inner, Caches.<CreditLineReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CreditLineReview> findCreditLineReviews(CreditLineReviewStore store, CreditLineReviewQuery query) {
        return query.apply(store.list());
    }
}
