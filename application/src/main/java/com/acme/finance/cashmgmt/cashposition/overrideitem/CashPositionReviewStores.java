package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionReviewStores {
    private CashPositionReviewStores() {}

    public static CashPositionReviewStore newMemoryCashPositionReviewStore() {
        return new MemoryCashPositionReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionReviewStore newCachedCashPositionReviewStore(CashPositionReviewStore inner, int ttl, Clock clock) {
        return new CachedCashPositionReviewStore(inner, Caches.<CashPositionReview>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CashPositionReview> findCashPositionReviews(CashPositionReviewStore store, CashPositionReviewQuery query) {
        return query.apply(store.list());
    }
}
