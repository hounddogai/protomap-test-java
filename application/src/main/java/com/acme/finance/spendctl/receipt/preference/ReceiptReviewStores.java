package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptReviewStores {
    private ReceiptReviewStores() {}

    public static ReceiptReviewStore newMemoryReceiptReviewStore() {
        return new MemoryReceiptReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptReviewStore newCachedReceiptReviewStore(ReceiptReviewStore inner, int ttl, Clock clock) {
        return new CachedReceiptReviewStore(inner, Caches.<ReceiptReview>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ReceiptReview> findReceiptReviews(ReceiptReviewStore store, ReceiptReviewQuery query) {
        return query.apply(store.list());
    }
}
