package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryReceiptReviewStores {
    private PrimaryReceiptReviewStores() {}

    public static PrimaryReceiptReviewStore newMemoryPrimaryReceiptReviewStore() {
        return new MemoryPrimaryReceiptReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryReceiptReviewStore newCachedPrimaryReceiptReviewStore(PrimaryReceiptReviewStore inner, int ttl, Clock clock) {
        return new CachedPrimaryReceiptReviewStore(
                inner,
                Caches.<PrimaryReceiptReview>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryReceiptReview> findPrimaryReceiptReviews(PrimaryReceiptReviewStore store, PrimaryReceiptReviewQuery query) {
        return query.apply(store.list());
    }
}
