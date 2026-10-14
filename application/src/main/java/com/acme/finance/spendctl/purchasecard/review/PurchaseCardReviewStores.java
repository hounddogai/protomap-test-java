package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardReviewStores {
    private PurchaseCardReviewStores() {}

    public static PurchaseCardReviewStore newMemoryPurchaseCardReviewStore() {
        return new MemoryPurchaseCardReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardReviewStore newCachedPurchaseCardReviewStore(PurchaseCardReviewStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardReviewStore(inner, Caches.<PurchaseCardReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardReview> findPurchaseCardReviews(PurchaseCardReviewStore store, PurchaseCardReviewQuery query) {
        return query.apply(store.list());
    }
}
