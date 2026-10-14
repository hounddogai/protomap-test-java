package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedSpendLimitReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedSpendLimitReviewStore store = CappedSpendLimitReviewStores.newMemoryCappedSpendLimitReviewStore();
        CappedSpendLimitReview item = CappedSpendLimitReviews.newCappedSpendLimitReview("code-268", "label-79");
        store.save(item);
        CappedSpendLimitReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
